package edu.sau.basicJavaLabs.lab3.controller;

public interface UnitCreator<T> {
    T create(String name);
}
