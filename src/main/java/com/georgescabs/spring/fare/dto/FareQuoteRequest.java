package com.georgescabs.spring.fare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class FareQuoteRequest {

	public final long serialVersionUID = 1L;

	@Positive double distanceinMiles;
	@PositiveOrZero double surgeMultiplier;
	@NotBlank String vehicleType;

	public double getDistanceinMiles() {
		return distanceinMiles;
	}

	public void setDistanceMiles(double value) {
		this.distanceinMiles = value;
	}

	public double getSurgeMultiplier() {
		return surgeMultiplier;
	}

	public void setSurgeMultiplier(double value) {
		this.surgeMultiplier = value;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String value) {
		this.vehicleType = value;
	}
}
