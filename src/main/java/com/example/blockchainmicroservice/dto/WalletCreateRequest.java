package com.example.blockchainmicroservice.dto;

public class WalletCreateRequest {

    private String label;
    private String privateKey;

    public String getLabel() {
        return label;
    }

    public String getPrivateKey() {
        return privateKey;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setPrivateKey(String privateKey) {
        this.privateKey = privateKey;
    }
}