package com.example.blockchainmicroservice.service;

import com.example.blockchainmicroservice.dto.WalletCreateRequest;
import com.example.blockchainmicroservice.dto.WalletResponse;
import com.example.blockchainmicroservice.exception.DuplicateWalletException;
import com.example.blockchainmicroservice.exception.WalletNotFoundException;
import com.example.blockchainmicroservice.model.WalletEntity;
import com.example.blockchainmicroservice.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.web3j.crypto.Credentials;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WalletServiceTest {

    @Mock
    private WalletRepository walletRepository;

    @InjectMocks
    private WalletService walletService;

    private static final String LABEL = "Account 1";

    private static final String PRIVATE_KEY =
            "59c6995e998f97a5a0044966f09453878690d0ebc64b6834e5baee5d075b077d";

    private static final String WALLET_ADDRESS =
            Credentials.create(PRIVATE_KEY).getAddress();

    @Test
    void saveWallet_ShouldSaveWallet_WhenWalletDoesNotExist() {
        WalletCreateRequest request = createWalletCreateRequest();

        when(walletRepository.findByAddressIgnoreCase(WALLET_ADDRESS))
                .thenReturn(Optional.empty());

        when(walletRepository.save(any(WalletEntity.class)))
                .thenAnswer(invocation -> {
                    WalletEntity wallet = invocation.getArgument(0);
                    wallet.setId(1L);
                    return wallet;
                });

        WalletResponse result = walletService.saveWallet(request);

        assertEquals(1L, result.getId());
        assertEquals(LABEL, result.getLabel());
        assertEquals(WALLET_ADDRESS, result.getAddress());

        verify(walletRepository).findByAddressIgnoreCase(WALLET_ADDRESS);
        verify(walletRepository).save(any(WalletEntity.class));
    }

    @Test
    void saveWallet_ShouldThrowDuplicateWalletException_WhenWalletAlreadyExists() {
        WalletCreateRequest request = createWalletCreateRequest();
        WalletEntity existingWallet = createWalletEntity();

        when(walletRepository.findByAddressIgnoreCase(WALLET_ADDRESS))
                .thenReturn(Optional.of(existingWallet));

        assertThrows(DuplicateWalletException.class, () -> {
            walletService.saveWallet(request);
        });

        verify(walletRepository).findByAddressIgnoreCase(WALLET_ADDRESS);
        verify(walletRepository, never()).save(any(WalletEntity.class));
    }

    @Test
    void getAllWallets_ShouldReturnAllWallets() {
        WalletEntity wallet = createWalletEntity();

        when(walletRepository.findAll())
                .thenReturn(List.of(wallet));


        List<WalletResponse> result = walletService.getAllWallets();


        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(LABEL, result.get(0).getLabel());
        assertEquals(WALLET_ADDRESS, result.get(0).getAddress());

        verify(walletRepository).findAll();
    }

    @Test
    void getPrivateKeyByAddress_ShouldReturnPrivateKey_WhenWalletExists() {

        WalletEntity wallet = createWalletEntity();

        when(walletRepository.findByAddressIgnoreCase(WALLET_ADDRESS))
                .thenReturn(Optional.of(wallet));


        String result = walletService.getPrivateKeyByAddress(WALLET_ADDRESS);


        assertEquals(PRIVATE_KEY, result);

        verify(walletRepository).findByAddressIgnoreCase(WALLET_ADDRESS);
    }

    @Test
    void getPrivateKeyByAddress_ShouldThrowWalletNotFoundException_WhenWalletDoesNotExist() {

        when(walletRepository.findByAddressIgnoreCase(WALLET_ADDRESS))
                .thenReturn(Optional.empty());


        assertThrows(WalletNotFoundException.class, () -> {
            walletService.getPrivateKeyByAddress(WALLET_ADDRESS);
        });

        verify(walletRepository).findByAddressIgnoreCase(WALLET_ADDRESS);
    }

    private WalletCreateRequest createWalletCreateRequest() {
        WalletCreateRequest request = new WalletCreateRequest();
        request.setLabel(LABEL);
        request.setPrivateKey(PRIVATE_KEY);
        return request;
    }

    private WalletEntity createWalletEntity() {
        WalletEntity wallet = new WalletEntity();
        wallet.setId(1L);
        wallet.setLabel(LABEL);
        wallet.setAddress(WALLET_ADDRESS);
        wallet.setPrivateKey(PRIVATE_KEY);
        return wallet;
    }
}