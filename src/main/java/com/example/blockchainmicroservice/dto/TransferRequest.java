/**
 * DTO used for ERC20 token transfer requests.
 *
 * This class represents the JSON body sent by the client when requesting
 * a token transfer. It contains the receiver wallet address and the token
 * amount to send.
 *
 * Example JSON:
 * {
 *   "toAddress": "0xA689515378f68d292FDf8D0D6c6Dc998bF08b85A",
 *   "amount": 1
 * }
 *
 * Erc20Controller receives this object with @RequestBody and passes its
 * values to Erc20Service to create and send the blockchain transaction.
 */
package com.example.blockchainmicroservice.dto;
import java.math.BigDecimal;

public class TransferRequest {
    private String toAddress;
    private BigDecimal amount;

    public String getToAddress() {
        return toAddress;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setToAddress(String toAddress) {
        this.toAddress = toAddress;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}