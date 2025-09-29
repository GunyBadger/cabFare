package com.georgescabs.spring.fare.dto;

import java.io.Serializable;

public class FareQuoteResponse implements Serializable {

	static final long serialVersionUID = 1L;

	private double baseFare;
	private double perMileRate;
	private double distanceinMiles;
	private double surgeMultiplier;
	private double total;

	public double getBaseFare() {
		return baseFare;
	}
	public void setBaseFare(double baseFare) {
		this.baseFare = baseFare;
	}
	public double getPerMileRate() {
		return perMileRate;
	}
	public void setPerMileRate(double perMileRate) {
		this.perMileRate = perMileRate;
	}
	public double getDistanceinMiles() {
		return distanceinMiles;
	}
	public void setDistanceinMiles(double distanceinMiles) {
		this.distanceinMiles = distanceinMiles;
	}
	public double getSurgeMultiplier() {
		return surgeMultiplier;
	}
	public void setSurgeMultiplier(double surgeMultiplier) {
		this.surgeMultiplier = surgeMultiplier;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}

}
