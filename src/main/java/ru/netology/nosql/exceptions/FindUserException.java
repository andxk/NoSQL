package ru.netology.nosql.exceptions;

public class FindUserException extends RuntimeException {
    public FindUserException(String msg) {
        super(msg);
    }
}
