package com.playgalaxy.commerce.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "wishlists")
public class Wishlist {
	@Id
	private String id;
	private String userId;
	private String gameId;
	
	public Wishlist(String userId, String gameId) {
		super();
		this.userId = userId;
		this.gameId = gameId;
	}
	
	public String getUserId() {
		return userId;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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

	public  void Wishlists() {
	   }
	

}
