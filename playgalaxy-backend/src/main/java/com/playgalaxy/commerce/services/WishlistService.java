package com.playgalaxy.commerce.services;

//import java.awt.List;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.playgalaxy.commerce.models.Wishlist;
import com.playgalaxy.commerce.repos.WishlistRepo;

@Service
public class WishlistService {
	@Autowired
    private WishlistRepo wishRepo;
	
	
    
    public List<Wishlist> viewWishlist(String userId){
 
    	
         List<Wishlist> list= wishRepo.findByUserId(userId);
         
         if(list==null) {
        	 System.out.print("Nothing Here!");
        	 return null;
         }
         
         return list;
    }
    
    
    
    
    public String addWishlist( String userId,String gameId) {
    	
    	if(wishRepo.findByUserIdAndGameId(userId, gameId) != null) {
    		return "Game Already Added In Your Wishlist Box";
    	}
    	
    	wishRepo.save(new Wishlist(userId, gameId));
    	
    	return "Game Added Successfully In Your Wishlist Box";
    }
    
    
    
    
    public String deleteWishlist(String id) {

    	wishRepo.deleteById(id);
    	
    	return "Game Delete Succefully In Your Wishlist Box"; 
    }
    
    
}
