package com.hasan.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.hasan.DTO.TransactionEvent;
import com.hasan.entity.TransactionHistory;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

	private final KafkaTemplate<String, TransactionEvent> kafkaTemplate;

	public void publishDepositEvent(TransactionHistory tx) {

		TransactionEvent event = buildEvent(tx);

		kafkaTemplate.send("money-deposit", event);
	}

	public void publishWithdrawEvent(TransactionHistory tx) {

		TransactionEvent event = buildEvent(tx);

		kafkaTemplate.send("money-withdraw", event);
	}

	public void publishTransferEvent(TransactionHistory tx) {

		TransactionEvent event = buildEvent(tx);

		kafkaTemplate.send("money-transfer", event);
	}

	private TransactionEvent buildEvent(TransactionHistory tx) {

		return TransactionEvent.builder().transactionReference(tx.getTransactionReference())
				.accountNumber(tx.getFromAccount()).amount(tx.getAmount()).transactionType(tx.getTransactionType())
				.status(tx.getTransactionStatus()).build();
	}
}