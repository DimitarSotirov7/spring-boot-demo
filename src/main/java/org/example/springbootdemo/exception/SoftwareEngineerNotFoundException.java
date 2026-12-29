package org.example.springbootdemo.exception;

public class SoftwareEngineerNotFoundException extends RuntimeException {

    public SoftwareEngineerNotFoundException(Integer id) {
        super("Software engineer " + id + " not found");
    }
}
