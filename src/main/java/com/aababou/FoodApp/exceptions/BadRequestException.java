package com.aababou.FoodApp.exceptions;

/*
author otman
    */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
