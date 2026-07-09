package com.example.blockchainmicroservice.mapper;
import com.example.blockchainmicroservice.dto.TokenRequest;
import com.example.blockchainmicroservice.dto.TokenResponse;
import com.example.blockchainmicroservice.model.TokenEntity;
import java.util.List;


public class TokenMapper {

    private TokenMapper() {
    }

    public static TokenEntity toEntity(TokenRequest tokenRequest) {
        return new TokenEntity(
                tokenRequest.getName(),
                tokenRequest.getSymbol(),
                tokenRequest.getContractAddress()
        );
    }

    public static TokenResponse toDto(TokenEntity tokenEntity) {
        return new TokenResponse(
                tokenEntity.getId(),
                tokenEntity.getName(),
                tokenEntity.getSymbol(),
                tokenEntity.getContractAddress()
        );
    }

    public static List<TokenResponse> toDtoList(List<TokenEntity> tokenEntities) {
        return tokenEntities.stream()
                .map(TokenMapper::toDto)
                .toList();
    }
}