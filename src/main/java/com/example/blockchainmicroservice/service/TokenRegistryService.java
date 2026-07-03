/**
 * Service for managing saved ERC20 token contract records.
 *
 * This service works with the local database through TokenRepository.
 * It does not communicate directly with the blockchain.
 *
 * It supports:
 * - saving a deployed token contract address
 * - reading all saved token records
 * - finding one token record by contract address
 *
 * The real token data and balances still live on the blockchain.
 * This service only stores useful metadata locally, such as name,
 * symbol, and contract address.
 */
package com.example.blockchainmicroservice.service;
import com.example.blockchainmicroservice.model.TokenEntity;
import com.example.blockchainmicroservice.repository.TokenRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TokenRegistryService {

    private final TokenRepository tokenRepository;

    public TokenRegistryService(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    public TokenEntity saveToken(TokenEntity tokenEntity) {
        return tokenRepository.save(tokenEntity);
    }

    public List<TokenEntity> getAllTokens() {
        return tokenRepository.findAll();
    }

    public TokenEntity getTokenByAddress(String contractAddress) {
        return tokenRepository.findByContractAddressIgnoreCase(contractAddress)
                .orElseThrow(() -> new RuntimeException("Token not found"));
    }
}