package com.georgescabs.spring.fare.service;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.georgescabs.spring.fare.dto.FareQuoteResponse;

public class FareCalculator {

	public FareQuoteResponse quote(double distanceMiles, double surgeMultiplier, String vehicleType) {
		String vType = vehicleType == null ? "base" : vehicleType.toLowerCase();

		double base, perMile;

		switch (vType) {
			case
				"car" -> {
					base = 3.50;
					perMile = 2.10;
				}
			case
				"suv" -> {
					base = 5.00;
					perMile = 3.50;
				}

			default ->
				throw new IllegalArgumentException("Unknown vehicle type, select car or suv ");
		}

		if (surgeMultiplier < 1.0)
			surgeMultiplier = 1.0;
			double subtotal = base + (perMile * distanceMiles);
			double total = Math.round(subtotal * surgeMultiplier * 100.0) / 100.0;

		FareQuoteResponse response = new FareQuoteResponse();

		response.setBaseFare(base);
		response.setPerMileRate(perMile);
		response.setDistanceinMiles(distanceMiles);
		response.setSurgeMultiplier(surgeMultiplier);
		response.setTotal(total);

		return response;
	}


	// send a 404 if you enter a vehicle not listed (found this little gem and figured out how to implement it)
	@ExceptionHandler(IllegalArgumentException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String, String> handleBadArgument(IllegalArgumentException ex){
		return Map.of("error", ex.getMessage());
	}

}
