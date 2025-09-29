package com.georgescabs.spring.fare.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.georgescabs.spring.fare.dto.FareQuoteRequest;
import com.georgescabs.spring.fare.dto.FareQuoteResponse;
import com.georgescabs.spring.fare.service.FareCalculator;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/fare")
public class FareController {

	final FareCalculator service;

	public FareController(FareCalculator service) {
		this.service = service;
	}

	@PostMapping("/quote")
	public ResponseEntity<FareQuoteResponse> quote(@Valid @RequestBody FareQuoteRequest request) {
		FareQuoteResponse response = service.quote(request.getDistanceinMiles(), request.getSurgeMultiplier(), request.getVehicleType());
		return ResponseEntity.ok(response);
	}

}
