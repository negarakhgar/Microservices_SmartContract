package com.example.blockchainmicroservice.dto;

public class WalletResponse {

    private Long id;
    private String label;
    private String address;

    public WalletResponse(Long id, String label, String address) {
        this.id = id;
        this.label = label;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public String getAddress() {
        return address;
    }
}