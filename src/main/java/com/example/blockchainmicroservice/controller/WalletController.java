package com.example.blockchainmicroservice.controller;

import com.example.blockchainmicroservice.dto.WalletCreateRequest;
import com.example.blockchainmicroservice.dto.WalletResponse;
import com.example.blockchainmicroservice.service.WalletService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public WalletResponse saveWallet(@RequestBody WalletCreateRequest request) {
        return walletService.saveWallet(request);
    }

    @GetMapping
    public List<WalletResponse> getAllWallets() {
        return walletService.getAllWallets();
    }
}