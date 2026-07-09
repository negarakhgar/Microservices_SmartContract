package com.example.blockchainmicroservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.protocol.core.Request;
import org.web3j.protocol.core.methods.request.Transaction;
import org.web3j.protocol.core.methods.response.EthCall;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class Erc20ServiceTest {

    @Mock
    private Web3j web3j;

    @Mock
    private WalletService walletService;

    @InjectMocks
    private Erc20Service erc20Service;

    private static final String TOKEN_ADDRESS =
            "0x1234567890123456789012345678901234567890";

    private static final String WALLET_ADDRESS =
            "0x9999999999999999999999999999999999999999";

    private static final String OWNER_ADDRESS =
            "0x1111111111111111111111111111111111111111";

    private static final String SPENDER_ADDRESS =
            "0x2222222222222222222222222222222222222222";

    @SuppressWarnings("unchecked")
    @Test
    void name_ShouldReturnTokenName() throws Exception {
        // Arrange
        Request<?, EthCall> request = mock(Request.class);

        EthCall response = new EthCall();
        response.setResult(encodeString("Ladan Token"));

        doReturn(request)
                .when(web3j)
                .ethCall(any(Transaction.class), eq(DefaultBlockParameterName.LATEST));

        when(request.send()).thenReturn(response);

        // Act
        String result = erc20Service.name(TOKEN_ADDRESS);

        // Assert
        assertEquals("Ladan Token", result);
    }

    @SuppressWarnings("unchecked")
    @Test
    void symbol_ShouldReturnTokenSymbol() throws Exception {
        // Arrange
        Request<?, EthCall> request = mock(Request.class);

        EthCall response = new EthCall();
        response.setResult(encodeString("LTK"));

        doReturn(request)
                .when(web3j)
                .ethCall(any(Transaction.class), eq(DefaultBlockParameterName.LATEST));

        when(request.send()).thenReturn(response);

        // Act
        String result = erc20Service.symbol(TOKEN_ADDRESS);

        // Assert
        assertEquals("LTK", result);
    }

    @SuppressWarnings("unchecked")
    @Test
    void decimals_ShouldReturnTokenDecimals() throws Exception {
        // Arrange
        Request<?, EthCall> request = mock(Request.class);

        EthCall response = new EthCall();
        response.setResult(encodeUint(BigInteger.valueOf(18)));

        doReturn(request)
                .when(web3j)
                .ethCall(any(Transaction.class), eq(DefaultBlockParameterName.LATEST));

        when(request.send()).thenReturn(response);

        // Act
        BigInteger result = erc20Service.decimals(TOKEN_ADDRESS);

        // Assert
        assertEquals(BigInteger.valueOf(18), result);
    }

    @SuppressWarnings("unchecked")
    @Test
    void totalSupply_ShouldReturnHumanReadableTotalSupply() throws Exception {
        // Arrange
        Request<?, EthCall> request = mock(Request.class);

        BigInteger rawTotalSupply = BigInteger.valueOf(1000)
                .multiply(BigInteger.TEN.pow(18));

        EthCall totalSupplyResponse = new EthCall();
        totalSupplyResponse.setResult(encodeUint(rawTotalSupply));

        EthCall decimalsResponse = new EthCall();
        decimalsResponse.setResult(encodeUint(BigInteger.valueOf(18)));

        doReturn(request)
                .when(web3j)
                .ethCall(any(Transaction.class), eq(DefaultBlockParameterName.LATEST));

        // First call = totalSupply()
        // Second call = decimals()
        when(request.send())
                .thenReturn(totalSupplyResponse)
                .thenReturn(decimalsResponse);

        // Act
        BigDecimal result = erc20Service.totalSupply(TOKEN_ADDRESS);

        // Assert
        assertEquals(0, new BigDecimal("1000").compareTo(result));
    }

    @SuppressWarnings("unchecked")
    @Test
    void balanceOf_ShouldReturnHumanReadableBalance() throws Exception {
        // Arrange
        Request<?, EthCall> request = mock(Request.class);

        BigInteger rawBalance = BigInteger.valueOf(5)
                .multiply(BigInteger.TEN.pow(18));

        EthCall balanceResponse = new EthCall();
        balanceResponse.setResult(encodeUint(rawBalance));

        EthCall decimalsResponse = new EthCall();
        decimalsResponse.setResult(encodeUint(BigInteger.valueOf(18)));

        doReturn(request)
                .when(web3j)
                .ethCall(any(Transaction.class), eq(DefaultBlockParameterName.LATEST));

        // First call = balanceOf()
        // Second call = decimals()
        when(request.send())
                .thenReturn(balanceResponse)
                .thenReturn(decimalsResponse);

        // Act
        BigDecimal result = erc20Service.balanceOf(TOKEN_ADDRESS, WALLET_ADDRESS);

        // Assert
        assertEquals(0, new BigDecimal("5").compareTo(result));
    }

    @SuppressWarnings("unchecked")
    @Test
    void allowance_ShouldReturnHumanReadableAllowance() throws Exception {
        // Arrange
        Request<?, EthCall> request = mock(Request.class);

        BigInteger rawAllowance = BigInteger.valueOf(3)
                .multiply(BigInteger.TEN.pow(18));

        EthCall allowanceResponse = new EthCall();
        allowanceResponse.setResult(encodeUint(rawAllowance));

        EthCall decimalsResponse = new EthCall();
        decimalsResponse.setResult(encodeUint(BigInteger.valueOf(18)));

        doReturn(request)
                .when(web3j)
                .ethCall(any(Transaction.class), eq(DefaultBlockParameterName.LATEST));

        // First call = allowance()
        // Second call = decimals()
        when(request.send())
                .thenReturn(allowanceResponse)
                .thenReturn(decimalsResponse);

        // Act
        BigDecimal result = erc20Service.allowance(
                TOKEN_ADDRESS,
                OWNER_ADDRESS,
                SPENDER_ADDRESS
        );

        // Assert
        assertEquals(0, new BigDecimal("3").compareTo(result));
    }

    private String encodeUint(BigInteger value) {
        return "0x" + encodeUintWithoutPrefix(value);
    }

    private String encodeUintWithoutPrefix(BigInteger value) {
        String hex = value.toString(16);
        return "0".repeat(64 - hex.length()) + hex;
    }

    private String encodeString(String value) {
        byte[] bytes = value.getBytes(StandardCharsets.UTF_8);

        String offset = encodeUintWithoutPrefix(BigInteger.valueOf(32));
        String length = encodeUintWithoutPrefix(BigInteger.valueOf(bytes.length));

        StringBuilder data = new StringBuilder();
        for (byte b : bytes) {
            data.append(String.format("%02x", b));
        }

        int remainder = data.length() % 64;
        if (remainder != 0) {
            data.append("0".repeat(64 - remainder));
        }

        return "0x" + offset + length + data;
    }
}