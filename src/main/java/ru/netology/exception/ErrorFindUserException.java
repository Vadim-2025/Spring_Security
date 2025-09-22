package ru.netology.exception;

public class ErrorFindUserException extends RuntimeException {
    public ErrorFindUserException(String msg) {
        super(msg);
    }
}