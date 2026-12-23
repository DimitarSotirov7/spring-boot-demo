package org.example.springbootdemo;

public class EngineerLimitReachedException extends RuntimeException {

    public EngineerLimitReachedException(int maxCount) {
        super("Cannot add more than " + maxCount + " software engineers");
    }
}
