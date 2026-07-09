package com.example.blockchainmicroservice.exception;

public class DuplicateTokenException extends RuntimeException {

    public DuplicateTokenException(String message) {
        super(message);
    }
}