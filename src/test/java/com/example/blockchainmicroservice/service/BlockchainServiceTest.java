package com.example.blockchainmicroservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.protocol.core.Request;
import org.web3j.protocol.core.methods.response.EthBlockNumber;
import org.web3j.protocol.core.methods.response.EthGetBalance;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BlockchainServiceTest {

    @Mock
    private Web3j web3j;

    @InjectMocks
    private BlockchainService blockchainService;

    @SuppressWarnings("unchecked")
    @Test
    void getBlockNumber_ShouldReturnLatestBlockNumber() throws Exception {

        Request<?, EthBlockNumber> request = mock(Request.class);

        EthBlockNumber response = new EthBlockNumber();
        response.setResult("0x10");

        doReturn(request).when(web3j).ethBlockNumber();
        when(request.send()).thenReturn(response);


        String result = blockchainService.getBlockNumber();


        assertEquals("16", result);
    }

    @SuppressWarnings("unchecked")
    @Test
    void getEthBalance_ShouldReturnBalanceInEther() throws Exception {

        String walletAddress = "0x1234567890123456789012345678901234567890";

        Request<?, EthGetBalance> request = mock(Request.class);

        EthGetBalance response = new EthGetBalance();
        response.setResult("0xde0b6b3a7640000"); // 1 ETH in Wei

        doReturn(request)
                .when(web3j)
                .ethGetBalance(walletAddress, DefaultBlockParameterName.LATEST);

        when(request.send()).thenReturn(response);


        BigDecimal result = blockchainService.getEthBalance(walletAddress);


        assertEquals(0, new BigDecimal("1").compareTo(result));
    }
}