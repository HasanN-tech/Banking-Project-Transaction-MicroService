package com.hasan.service;

import java.util.List;

import com.hasan.DTO.DepositRequest;
import com.hasan.DTO.TransactionResponse;
import com.hasan.DTO.TransferRequest;
import com.hasan.DTO.WithdrawRequest;

public interface TransactionService {

	TransactionResponse deposit(DepositRequest request);

	TransactionResponse withdraw(WithdrawRequest request);

	TransactionResponse transfer(TransferRequest request);

	List<TransactionResponse> getAccountHistory(String accountNumber);
}