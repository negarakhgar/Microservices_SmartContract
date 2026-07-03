/**
 * REST controller for ERC20 token operations.
 *
 * This controller exposes endpoints for reading ERC20 token data
 * and sending token transfer transactions. It receives the token
 * contract address from the URL and delegates the blockchain logic
 * to Erc20Service.
 *
 * Supported operations:
 * - read token name
 * - read token symbol
 * - read token balance of a wallet
 * - transfer tokens to another wallet
 */
package com.example.blockchainmicroservice.controller;
import com.example.blockchainmicroservice.dto.TransferRequest;
import com.example.blockchainmicroservice.service.Erc20Service;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/tokens")
public class Erc20Controller {

    private final Erc20Service erc20Service;

    public Erc20Controller(Erc20Service erc20Service) {
        this.erc20Service = erc20Service;
    }

    @GetMapping("/{tokenAddress}/name")
    public String getName(@PathVariable String tokenAddress) throws Exception {
        return erc20Service.name(tokenAddress);
    }

    @GetMapping("/{tokenAddress}/symbol")
    public String getSymbol(@PathVariable String tokenAddress) throws Exception {
        return erc20Service.symbol(tokenAddress);
    }

    @GetMapping("/{tokenAddress}/balance/{walletAddress}")
    public BigDecimal getBalance(
            @PathVariable String tokenAddress,
            @PathVariable String walletAddress
    ) throws Exception {
        return erc20Service.balanceOf(tokenAddress, walletAddress);
    }

    @PostMapping("/{tokenAddress}/transfer")
    public String transfer(
            @PathVariable String tokenAddress,
            @RequestBody TransferRequest request
    ) throws Exception {
        return erc20Service.transfer(
                tokenAddress,
                request.getToAddress(),
                request.getAmount()
        );
    }
}