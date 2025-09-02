package com.aababou.FoodApp.exceptions;

/*
author otman
    */
public class UnauthorizedAccessException extends RuntimeException {

    public UnauthorizedAccessException(String message) {
        super(message);
    }
}
