package com.hasan.DTO;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponse {

	private Long transactionId;

	private String transactionReference;

	private String fromAccount;

	private String toAccount;

	private BigDecimal amount;

	private String transactionType;

	private String transactionStatus;

	private String remarks;

	private LocalDateTime transactionDate;
}