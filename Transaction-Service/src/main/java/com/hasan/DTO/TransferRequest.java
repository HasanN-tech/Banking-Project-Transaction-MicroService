package com.hasan.DTO;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequest {

	@NotBlank
	private String fromAccount;

	@NotBlank
	private String toAccount;

	@NotNull
	@DecimalMin(value = "1")
	private BigDecimal amount;
}