package com.crimsonlogic.employeemanagementsystem.exception;

public class EmployeeException extends Exception {
    private String message;
    public EmployeeException(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "Employee Error: " + message;
    }
}