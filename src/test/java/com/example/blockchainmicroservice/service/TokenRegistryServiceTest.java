package com.example.blockchainmicroservice.service;

import com.example.blockchainmicroservice.dto.TokenRequest;
import com.example.blockchainmicroservice.dto.TokenResponse;
import com.example.blockchainmicroservice.exception.DuplicateTokenException;
import com.example.blockchainmicroservice.exception.InvalidTokenException;
import com.example.blockchainmicroservice.exception.TokenNotFoundException;
import com.example.blockchainmicroservice.model.TokenEntity;
import com.example.blockchainmicroservice.repository.TokenRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TokenRegistryServiceTest {

    @Mock
    private TokenRepository tokenRepository;

    @InjectMocks
    private TokenRegistryService tokenRegistryService;

    private static final String TOKEN_NAME = "Ladan Token";
    private static final String TOKEN_SYMBOL = "LTK";
    private static final String CONTRACT_ADDRESS =
            "0x1234567890123456789012345678901234567890";

    @Test
    void saveToken_ShouldSaveToken_WhenRequestIsValid() {

        TokenRequest request = createTokenRequest();

        TokenEntity savedEntity = createTokenEntity();
        savedEntity.setId(1L);

        when(tokenRepository.findByContractAddressIgnoreCase(CONTRACT_ADDRESS))
                .thenReturn(Optional.empty());

        when(tokenRepository.save(any(TokenEntity.class)))
                .thenReturn(savedEntity);


        TokenResponse result = tokenRegistryService.saveToken(request);


        assertEquals(TOKEN_NAME, result.getName());
        assertEquals(TOKEN_SYMBOL, result.getSymbol());
        assertEquals(CONTRACT_ADDRESS, result.getContractAddress());

        verify(tokenRepository).findByContractAddressIgnoreCase(CONTRACT_ADDRESS);
        verify(tokenRepository).save(any(TokenEntity.class));
    }

    @Test
    void saveToken_ShouldThrowDuplicateTokenException_WhenAddressAlreadyExists() {

        TokenRequest request = createTokenRequest();
        TokenEntity existingEntity = createTokenEntity();

        when(tokenRepository.findByContractAddressIgnoreCase(CONTRACT_ADDRESS))
                .thenReturn(Optional.of(existingEntity));


        assertThrows(DuplicateTokenException.class, () -> {
            tokenRegistryService.saveToken(request);
        });

        verify(tokenRepository).findByContractAddressIgnoreCase(CONTRACT_ADDRESS);
        verify(tokenRepository, never()).save(any(TokenEntity.class));
    }

    @Test
    void saveToken_ShouldThrowInvalidTokenException_WhenRequestIsNull() {

        assertThrows(InvalidTokenException.class, () -> {
            tokenRegistryService.saveToken(null);
        });

        verifyNoInteractions(tokenRepository);
    }

    @Test
    void saveToken_ShouldThrowInvalidTokenException_WhenNameIsBlank() {

        TokenRequest request = createTokenRequest();
        request.setName(" ");


        assertThrows(InvalidTokenException.class, () -> {
            tokenRegistryService.saveToken(request);
        });

        verifyNoInteractions(tokenRepository);
    }

    @Test
    void saveToken_ShouldThrowInvalidTokenException_WhenContractAddressIsInvalid() {

        TokenRequest request = createTokenRequest();
        request.setContractAddress("123");


        assertThrows(InvalidTokenException.class, () -> {
            tokenRegistryService.saveToken(request);
        });

        verifyNoInteractions(tokenRepository);
    }

    @Test
    void getAllTokens_ShouldReturnAllTokens() {

        TokenEntity tokenEntity = createTokenEntity();

        when(tokenRepository.findAll())
                .thenReturn(List.of(tokenEntity));


        List<TokenResponse> result = tokenRegistryService.getAllTokens();


        assertEquals(1, result.size());
        assertEquals(TOKEN_NAME, result.get(0).getName());
        assertEquals(TOKEN_SYMBOL, result.get(0).getSymbol());
        assertEquals(CONTRACT_ADDRESS, result.get(0).getContractAddress());

        verify(tokenRepository).findAll();
    }

    @Test
    void getTokenByAddress_ShouldReturnToken_WhenTokenExists() {

        TokenEntity tokenEntity = createTokenEntity();

        when(tokenRepository.findByContractAddressIgnoreCase(CONTRACT_ADDRESS))
                .thenReturn(Optional.of(tokenEntity));


        TokenResponse result = tokenRegistryService.getTokenByAddress(CONTRACT_ADDRESS);


        assertEquals(TOKEN_NAME, result.getName());
        assertEquals(TOKEN_SYMBOL, result.getSymbol());
        assertEquals(CONTRACT_ADDRESS, result.getContractAddress());

        verify(tokenRepository).findByContractAddressIgnoreCase(CONTRACT_ADDRESS);
    }

    @Test
    void getTokenByAddress_ShouldThrowTokenNotFoundException_WhenTokenDoesNotExist() {

        when(tokenRepository.findByContractAddressIgnoreCase(CONTRACT_ADDRESS))
                .thenReturn(Optional.empty());


        assertThrows(TokenNotFoundException.class, () -> {
            tokenRegistryService.getTokenByAddress(CONTRACT_ADDRESS);
        });

        verify(tokenRepository).findByContractAddressIgnoreCase(CONTRACT_ADDRESS);
    }

    private TokenRequest createTokenRequest() {
        TokenRequest request = new TokenRequest();
        request.setName(TOKEN_NAME);
        request.setSymbol(TOKEN_SYMBOL);
        request.setContractAddress(CONTRACT_ADDRESS);
        return request;
    }

    private TokenEntity createTokenEntity() {
        TokenEntity entity = new TokenEntity();
        entity.setName(TOKEN_NAME);
        entity.setSymbol(TOKEN_SYMBOL);
        entity.setContractAddress(CONTRACT_ADDRESS);
        return entity;
    }
}