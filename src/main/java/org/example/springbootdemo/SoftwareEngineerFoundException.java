package org.example.springbootdemo;

public class SoftwareEngineerFoundException extends RuntimeException {

    public SoftwareEngineerFoundException(Integer id) {
        super("Software engineer " + id + " already exists");
    }
}
