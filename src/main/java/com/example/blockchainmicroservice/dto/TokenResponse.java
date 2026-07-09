package com.example.blockchainmicroservice.dto;

public class TokenResponse {

    private Long id;
    private String name;
    private String symbol;
    private String contractAddress;

    public TokenResponse(Long id, String name, String symbol, String contractAddress) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
        this.contractAddress = contractAddress;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getContractAddress() {
        return contractAddress;
    }
}