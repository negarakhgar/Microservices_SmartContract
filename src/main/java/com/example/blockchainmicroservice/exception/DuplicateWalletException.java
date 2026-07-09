package com.example.blockchainmicroservice.exception;

public class DuplicateWalletException extends RuntimeException {

    public DuplicateWalletException(String message) {
        super(message);
    }
}