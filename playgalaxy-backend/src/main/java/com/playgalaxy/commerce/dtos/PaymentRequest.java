package com.playgalaxy.commerce.dtos;

public class PaymentRequest {
	
	private String userId;
	private String gameId;
	private double amound;
	
	public PaymentRequest(String userId, String gameId, double amound) {
		this.userId = userId;
		this.gameId = gameId;
		this.amound = amound;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getGameId() {
		return gameId;
	}
	public void setGameId(String gameId) {
		this.gameId = gameId;
	}
	public double getAmound() {
		return amound;
	}
	public void setAmound(double amound) {
		this.amound = amound;
	}
	
	
	
}
