package com.example.blockchainmicroservice.dto;

import java.math.BigDecimal;

public class TransferFromRequest {

    private String senderAddress;
    private String fromAddress;
    private String toAddress;
    private BigDecimal amount;

    public String getSenderAddress() {
        return senderAddress;
    }

    public String getFromAddress() {
        return fromAddress;
    }

    public String getToAddress() {
        return toAddress;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setSenderAddress(String senderAddress) {
        this.senderAddress = senderAddress;
    }

    public void setFromAddress(String fromAddress) {
        this.fromAddress = fromAddress;
    }

    public void setToAddress(String toAddress) {
        this.toAddress = toAddress;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}