package edu.sau.basicJavaLabs.lab2;

import java.util.Random;
import java.util.Scanner;

/**
 * Лабораторна робота №2. Створення матриці цілих чисел та обчислення її характеристик.
 */
public class MatrixApp {
    private static final int MAX_DIMENSION = 20;
    private static final int MIN_RANDOM_VALUE = 1;
    private static final int MAX_RANDOM_VALUE = 60;
    private static final int MODE_MANUAL = 1;
    private static final int MODE_RANDOM = 2;

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        System.out.println("Обробка матриці цілих чисел (максимальний розмір "
                + MAX_DIMENSION + "x" + MAX_DIMENSION + ")");

        int height = readIntInRange("Введіть висоту (кількість рядків, 1-" + MAX_DIMENSION + "): ",
                1, MAX_DIMENSION);
        int width = readIntInRange("Введіть ширину (кількість стовпців, 1-" + MAX_DIMENSION + "): ",
                1, MAX_DIMENSION);

        int[][] matrix = selectFillMode() == MODE_MANUAL
                ? createManualMatrix(height, width)
                : createRandomMatrix(height, width);

        printMatrix(matrix);
        printStatistics(matrix);
    }

    private static int selectFillMode() {
        System.out.println("\nОберіть спосіб створення матриці:");
        System.out.println("  " + MODE_MANUAL + ") ручне введення з клавіатури");
        System.out.println("  " + MODE_RANDOM + ") рандомна генерація у діапазоні ["
                + MIN_RANDOM_VALUE + "; " + MAX_RANDOM_VALUE + "]");
        return readIntInRange("Ваш вибір: ", MODE_MANUAL, MODE_RANDOM);
    }

    private static int[][] createManualMatrix(int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        System.out.println("Вводьте елементи кожного рядка через пробіл:");
        for (int i = 0; i < rows; i++) {
            matrix[i] = readRow(i + 1, cols);
        }
        return matrix;
    }

    private static int[] readRow(int rowIndex, int cols) {
        while (true) {
            System.out.print("Рядок " + rowIndex + " (потрібно чисел: " + cols + "): ");
            String line = SCANNER.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("  Помилка: рядок не може бути порожнім.");
                continue;
            }
            String[] tokens = line.split("\\s+");
            if (tokens.length != cols) {
                System.out.println("  Помилка: очікується рівно " + cols + " чисел.");
                continue;
            }
            try {
                int[] row = new int[cols];
                for (int j = 0; j < cols; j++) {
                    row[j] = Integer.parseInt(tokens[j]);
                }
                return row;
            } catch (NumberFormatException e) {
                System.out.println("  Помилка: усі елементи рядка мають бути цілими числами.");
            }
        }
    }

    private static int[][] createRandomMatrix(int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = RANDOM.nextInt(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE + 1);
            }
        }
        return matrix;
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("  Помилка: число має належати діапазону [" + min + "; " + max + "].");
            } catch (NumberFormatException e) {
                System.out.println("  Помилка: \"" + input + "\" не є цілим числом.");
            }
        }
    }

    private static int findMin(int[][] matrix) {
        int min = Integer.MAX_VALUE;
        for (int[] row : matrix) {
            for (int value : row) {
                if (value < min) min = value;
            }
        }
        return min;
    }

    private static int findMax(int[][] matrix) {
        int max = Integer.MIN_VALUE;
        for (int[] row : matrix) {
            for (int value : row) {
                if (value > max) max = value;
            }
        }
        return max;
    }

    private static double calculateArithmeticMean(int[][] matrix) {
        long sum = 0;
        int total = matrix.length * matrix[0].length;
        for (int[] row : matrix) {
            for (int value : row) {
                sum += value;
            }
        }
        return (double) sum / total;
    }

    private static double calculateGeometricMean(int[][] matrix) {
        double logSum = 0.0;
        int total = matrix.length * matrix[0].length;
        for (int[] row : matrix) {
            for (int value : row) {
                if (value <= 0) return -1.0;
                logSum += Math.log(value);
            }
        }
        return Math.exp(logSum / total);
    }

    private static void printMatrix(int[][] matrix) {
        System.out.println("\nМатриця " + matrix.length + "x" + matrix[0].length + ":");
        for (int[] row : matrix) {
            StringBuilder sb = new StringBuilder("|");
            for (int value : row) {
                sb.append(String.format("%5d", value));
            }
            System.out.println(sb.append(" |"));
        }
    }

    private static void printStatistics(int[][] matrix) {
        System.out.println("\nМінімальний елемент:  " + findMin(matrix));
        System.out.println("Максимальний елемент: " + findMax(matrix));
        System.out.printf("Середнє арифметичне:  %.3f%n", calculateArithmeticMean(matrix));

        double geometric = calculateGeometricMean(matrix);
        if (geometric < 0) {
            System.out.println("Середнє геометричне:  не обчислюється (є нульові або від'ємні елементи)");
        } else {
            System.out.printf("Середнє геометричне:  %.3f%n", geometric);
        }
    }
}
