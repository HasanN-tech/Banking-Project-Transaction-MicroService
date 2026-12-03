package com.hasan.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hasan.DTO.DepositRequest;
import com.hasan.DTO.TransactionResponse;
import com.hasan.DTO.TransferRequest;
import com.hasan.DTO.WithdrawRequest;
import com.hasan.service.TransactionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@Validated
public class TransactionController {

	private final TransactionService transactionService;

	/**
	 * Deposit Money
	 */
	@PostMapping("/deposit")
	public ResponseEntity<TransactionResponse> deposit(@Valid @RequestBody DepositRequest request) {

		TransactionResponse response = transactionService.deposit(request);

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	/**
	 * Withdraw Money
	 */
	@PostMapping("/withdraw")
	public ResponseEntity<TransactionResponse> withdraw(@Valid @RequestBody WithdrawRequest request) {

		TransactionResponse response = transactionService.withdraw(request);

		return ResponseEntity.ok(response);
	}

	/**
	 * Fund Transfer
	 */
	@PostMapping("/transfer")
	public ResponseEntity<TransactionResponse> transfer(@Valid @RequestBody TransferRequest request) {

		TransactionResponse response = transactionService.transfer(request);

		return ResponseEntity.ok(response);
	}

	/**
	 * Transaction History
	 */
	@GetMapping("/history/{accountNumber}")
	public ResponseEntity<List<TransactionResponse>> getTransactionHistory(@PathVariable String accountNumber) {

		List<TransactionResponse> response = transactionService.getAccountHistory(accountNumber);

		return ResponseEntity.ok(response);
	}
}