package edu.sau.basicJavaLabs.lab4.controller;

public interface UnitCreator<T> {
    T create(String name);
}
