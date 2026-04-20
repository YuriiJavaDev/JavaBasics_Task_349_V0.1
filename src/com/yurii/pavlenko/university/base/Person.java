package com.yurii.pavlenko.university.base;

/**
 * Abstract template for a person.
 * Can contain regular (mutable) fields unlike an interface.
 */
public abstract class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }
}