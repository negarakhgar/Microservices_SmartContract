package com.example.blockchainmicroservice.controller;

import com.example.blockchainmicroservice.dto.TokenRequest;
import com.example.blockchainmicroservice.dto.TokenResponse;
import com.example.blockchainmicroservice.service.TokenRegistryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/token-registry")
public class TokenRegistryController {

    private final TokenRegistryService tokenRegistryService;

    public TokenRegistryController(TokenRegistryService tokenRegistryService) {
        this.tokenRegistryService = tokenRegistryService;
    }

    @PostMapping
    public TokenResponse saveToken(@RequestBody TokenRequest tokenRequest) {
        return tokenRegistryService.saveToken(tokenRequest);
    }

    @GetMapping
    public List<TokenResponse> getAllTokens() {
        return tokenRegistryService.getAllTokens();
    }

    @GetMapping("/{contractAddress}")
    public TokenResponse getTokenByAddress(@PathVariable String contractAddress) {
        return tokenRegistryService.getTokenByAddress(contractAddress);
    }
}