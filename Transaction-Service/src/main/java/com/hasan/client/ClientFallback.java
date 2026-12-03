package com.hasan.client;

import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.hasan.DTO.AccountValidationResponse;
import com.hasan.DTO.BalanceUpdateRequest;
import com.hasan.exception.ServiceUnavailableException;

@Component
public class ClientFallback implements AccountClient {

	private static final Logger log = LoggerFactory.getLogger(ClientFallback.class);

	@Override
	public ResponseEntity<AccountValidationResponse> validation(String accNo) {

		log.error("Account Service fallback triggered: validation");
		throw new ServiceUnavailableException("Account Service is currently unavailable. Please try again later.");
	}

	@Override
	public ResponseEntity<BigDecimal> getBalance(String accNo) {

		log.error("Account Service fallback triggered: getBalance");
		throw new ServiceUnavailableException("Account Service is currently unavailable. Please try again later.");
	}

	@Override
	public ResponseEntity<String> updateBalance(BalanceUpdateRequest req) {

		log.error("Account Service fallback triggered: updateBalance");
		throw new ServiceUnavailableException("Account Service is currently unavailable. Please try again later.");
	}
}