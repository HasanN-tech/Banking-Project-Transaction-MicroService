package com.hasan.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hasan.DTO.AccountValidationResponse;
import com.hasan.DTO.BalanceUpdateRequest;
import com.hasan.DTO.DepositRequest;
import com.hasan.DTO.TransactionResponse;
import com.hasan.DTO.TransferRequest;
import com.hasan.DTO.WithdrawRequest;
import com.hasan.client.AccountClient;
import com.hasan.entity.TransactionHistory;
import com.hasan.exception.BusinessException;
import com.hasan.kafka.KafkaProducerService;
import com.hasan.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionServiceImpl implements TransactionService {

	private final TransactionRepository repository;

	private final AccountClient accountClient;

	private final KafkaProducerService kafkaProducer;

	@Override
	public TransactionResponse deposit(DepositRequest request) {

		validateAccount(request.getAccountNumber());

		BalanceUpdateRequest updateRequest = BalanceUpdateRequest.builder().accountNumber(request.getAccountNumber())
				.amount(request.getAmount()).operation("CREDIT").build();

		accountClient.updateBalance(updateRequest);

		TransactionHistory transaction = TransactionHistory.builder().transactionReference(generateReference())
				.fromAccount(request.getAccountNumber()).amount(request.getAmount()).transactionType("DEPOSIT")
				.transactionStatus("SUCCESS").remarks("Amount Deposited").createdAt(LocalDateTime.now()).build();

		repository.save(transaction);

		kafkaProducer.publishDepositEvent(transaction);

		return mapToResponse(transaction);
	}

	@Override
	public TransactionResponse withdraw(WithdrawRequest request) {

		validateAccount(request.getAccountNumber());

		BigDecimal balance = accountClient.getBalance(request.getAccountNumber()).getBody();

		if (balance.compareTo(request.getAmount()) < 0) {

			throw new BusinessException("Insufficient Balance");
		}

		BalanceUpdateRequest updateRequest = BalanceUpdateRequest.builder().accountNumber(request.getAccountNumber())
				.amount(request.getAmount()).operation("DEBIT").build();

		accountClient.updateBalance(updateRequest);

		TransactionHistory transaction = TransactionHistory.builder().transactionReference(generateReference())
				.fromAccount(request.getAccountNumber()).amount(request.getAmount()).transactionType("WITHDRAW")
				.transactionStatus("SUCCESS").remarks("Amount Withdrawn").createdAt(LocalDateTime.now()).build();

		repository.save(transaction);

		kafkaProducer.publishWithdrawEvent(transaction);

		return mapToResponse(transaction);
	}

	@Override
	public TransactionResponse transfer(TransferRequest request) {

		validateAccount(request.getFromAccount());

		validateAccount(request.getToAccount());

		BigDecimal balance = accountClient.getBalance(request.getFromAccount()).getBody();

		if (balance.compareTo(request.getAmount()) < 0) {

			throw new BusinessException("Insufficient Balance");
		}

		accountClient.updateBalance(BalanceUpdateRequest.builder().accountNumber(request.getFromAccount())
				.amount(request.getAmount()).operation("DEBIT").build());

		accountClient.updateBalance(BalanceUpdateRequest.builder().accountNumber(request.getToAccount())
				.amount(request.getAmount()).operation("CREDIT").build());

		TransactionHistory transaction = TransactionHistory.builder().transactionReference(generateReference())
				.fromAccount(request.getFromAccount()).toAccount(request.getToAccount()).amount(request.getAmount())
				.transactionType("TRANSFER").transactionStatus("SUCCESS").remarks("Fund Transfer")
				.createdAt(LocalDateTime.now()).build();

		repository.save(transaction);

		kafkaProducer.publishTransferEvent(transaction);

		return mapToResponse(transaction);
	}

	@Override
	@Transactional(readOnly = true)
	public List<TransactionResponse> getAccountHistory(String accountNumber) {

		List<TransactionHistory> transactions = repository.findByFromAccountOrToAccount(accountNumber, accountNumber);

		return transactions.stream().map(this::mapToResponse).toList();
	}

	private void validateAccount(String accountNumber) {

		AccountValidationResponse response = accountClient.validation(accountNumber).getBody();

		if (!response.isValid()) {

			throw new BusinessException("Invalid Account");
		}

		if (!"ACTIVE".equals(response.getAccountStatus())) {

			throw new BusinessException("Account is not active");
		}
	}

	private String generateReference() {

		return "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	}

	private TransactionResponse mapToResponse(TransactionHistory tx) {

		return TransactionResponse.builder().transactionId(tx.getTransactionId())
				.transactionReference(tx.getTransactionReference()).fromAccount(tx.getFromAccount())
				.toAccount(tx.getToAccount()).amount(tx.getAmount()).transactionType(tx.getTransactionType())
				.transactionStatus(tx.getTransactionStatus()).transactionDate(tx.getCreatedAt())
				.remarks(tx.getRemarks()).build();
	}
}