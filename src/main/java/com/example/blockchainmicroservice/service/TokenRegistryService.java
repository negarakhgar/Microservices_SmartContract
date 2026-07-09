package com.example.blockchainmicroservice.service;
import com.example.blockchainmicroservice.dto.TokenRequest;
import com.example.blockchainmicroservice.dto.TokenResponse;
import com.example.blockchainmicroservice.exception.DuplicateTokenException;
import com.example.blockchainmicroservice.exception.InvalidTokenException;
import com.example.blockchainmicroservice.exception.TokenNotFoundException;
import com.example.blockchainmicroservice.mapper.TokenMapper;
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

    public TokenResponse saveToken(TokenRequest tokenRequest) {
        validateTokenRequest(tokenRequest);

        boolean exists = tokenRepository
                .findByContractAddressIgnoreCase(tokenRequest.getContractAddress())
                .isPresent();

        if (exists) {
            throw new DuplicateTokenException("Token contract address already exists");
        }

        TokenEntity tokenEntity = TokenMapper.toEntity(tokenRequest);

        TokenEntity savedToken = tokenRepository.save(tokenEntity);

        return TokenMapper.toDto(savedToken);
    }

    public List<TokenResponse> getAllTokens() {
        List<TokenEntity> tokenEntities = tokenRepository.findAll();

        return TokenMapper.toDtoList(tokenEntities);
    }

    public TokenResponse getTokenByAddress(String contractAddress) {
        TokenEntity tokenEntity = tokenRepository
                .findByContractAddressIgnoreCase(contractAddress)
                .orElseThrow(() -> new TokenNotFoundException("Token not found"));

        return TokenMapper.toDto(tokenEntity);
    }

    private void validateTokenRequest(TokenRequest tokenRequest) {
        if (tokenRequest == null) {
            throw new InvalidTokenException("Request body is required");
        }

        if (isBlank(tokenRequest.getName())) {
            throw new InvalidTokenException("Token name is required");
        }

        if (isBlank(tokenRequest.getSymbol())) {
            throw new InvalidTokenException("Token symbol is required");
        }

        if (isBlank(tokenRequest.getContractAddress())) {
            throw new InvalidTokenException("Contract address is required");
        }

        if (!tokenRequest.getContractAddress().startsWith("0x")
                || tokenRequest.getContractAddress().length() != 42) {
            throw new InvalidTokenException("Invalid contract address format");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}