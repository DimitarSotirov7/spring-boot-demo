package org.example.springbootdemo;

public class SoftwareEngineerNotFoundException extends RuntimeException {

    public SoftwareEngineerNotFoundException(Integer id) {
        super("Software engineer " + id + " not found");
    }
}
