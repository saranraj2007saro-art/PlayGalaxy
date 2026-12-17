package com.playgalaxy.commerce.repos;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.playgalaxy.commerce.models.Wishlist;

@Repository
public interface WishlistRepo extends MongoRepository<Wishlist,String>{
	
	List<Wishlist> findByUserId(String userId);
	
	void deleteByUserIdAndGameId(String userId,String gameId);
	
	Wishlist findByUserIdAndGameId(String userId,String gameId);
	
}
