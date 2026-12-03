package com.hasan.client;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.hasan.DTO.AccountValidationResponse;
import com.hasan.DTO.BalanceUpdateRequest;

@FeignClient(name = "account-service", fallback = ClientFallback.class)
public interface AccountClient {

	@GetMapping("/api/accounts/validate/{accNo}")
	public ResponseEntity<AccountValidationResponse> validation(@PathVariable String accNo);

	@GetMapping("/api/accounts/balance/{accNo}")
	public ResponseEntity<BigDecimal> getBalance(@PathVariable String accNo);
	
	@PutMapping("/api/accounts/updateBalance")
	public ResponseEntity<String> updateBalance(@RequestBody BalanceUpdateRequest req);
}
