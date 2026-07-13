package com.example.blockchainmicroservice.controller;

import com.example.blockchainmicroservice.dto.ApproveRequest;
import com.example.blockchainmicroservice.dto.TransferFromRequest;
import com.example.blockchainmicroservice.dto.TransferRequest;
import com.example.blockchainmicroservice.service.Erc20Service;
import org.springframework.web.bind.annotation.*;
import com.example.blockchainmicroservice.dto.MintRequest;
import com.example.blockchainmicroservice.dto.BurnRequest;
import java.math.BigDecimal;
import java.math.BigInteger;

@RestController
@RequestMapping("/api/tokens")
public class Erc20Controller {

    private final Erc20Service erc20Service;

    public Erc20Controller(Erc20Service erc20Service) {
        this.erc20Service = erc20Service;
    }

    @GetMapping("/{tokenAddress}/name")
    public String name(@PathVariable String tokenAddress) throws Exception {
        return erc20Service.name(tokenAddress);
    }

    @GetMapping("/{tokenAddress}/symbol")
    public String symbol(@PathVariable String tokenAddress) throws Exception {
        return erc20Service.symbol(tokenAddress);
    }

    @GetMapping("/{tokenAddress}/decimals")
    public BigInteger decimals(@PathVariable String tokenAddress) throws Exception {
        return erc20Service.decimals(tokenAddress);
    }

    @GetMapping("/{tokenAddress}/total-supply")
    public BigDecimal totalSupply(@PathVariable String tokenAddress) throws Exception {
        return erc20Service.totalSupply(tokenAddress);
    }

    @GetMapping("/{tokenAddress}/balance/{walletAddress}")
    public BigDecimal balanceOf(
            @PathVariable String tokenAddress,
            @PathVariable String walletAddress
    ) throws Exception {
        return erc20Service.balanceOf(tokenAddress, walletAddress);
    }

    @GetMapping("/{tokenAddress}/allowance/{ownerAddress}/{spenderAddress}")
    public BigDecimal allowance(
            @PathVariable String tokenAddress,
            @PathVariable String ownerAddress,
            @PathVariable String spenderAddress
    ) throws Exception {
        return erc20Service.allowance(tokenAddress, ownerAddress, spenderAddress);
    }

    @PostMapping("/{tokenAddress}/transfer")
    public String transfer(
            @PathVariable String tokenAddress,
            @RequestBody TransferRequest request
    ) throws Exception {
        return erc20Service.transfer(
                tokenAddress,
                request.getSenderAddress(),
                request.getToAddress(),
                request.getAmount()
        );
    }

    @PostMapping("/{tokenAddress}/approve")
    public String approve(
            @PathVariable String tokenAddress,
            @RequestBody ApproveRequest request
    ) throws Exception {
        return erc20Service.approve(
                tokenAddress,
                request.getSenderAddress(),
                request.getSpenderAddress(),
                request.getAmount()
        );
    }

    @PostMapping("/{tokenAddress}/transfer-from")
    public String transferFrom(
            @PathVariable String tokenAddress,
            @RequestBody TransferFromRequest request
    ) throws Exception {
        return erc20Service.transferFrom(
                tokenAddress,
                request.getSenderAddress(),
                request.getFromAddress(),
                request.getToAddress(),
                request.getAmount()
        );
    }

    @PostMapping("/{tokenAddress}/mint")
    public String mint(
            @PathVariable String tokenAddress,
            @RequestBody MintRequest request
    ) throws Exception {
        return erc20Service.mint(
                tokenAddress,
                request.getSenderAddress(),
                request.getToAddress(),
                request.getAmount()
        );
    }

    @PostMapping("/{tokenAddress}/burn")
    public String burn(
            @PathVariable String tokenAddress,
            @RequestBody BurnRequest request
    ) throws Exception {
        return erc20Service.burn(
                tokenAddress,
                request.getSenderAddress(),
                request.getAmount()
        );
    }
}