package com.playgalaxy.commerce.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.playgalaxy.commerce.models.Wishlist;
import com.playgalaxy.commerce.services.WishlistService;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {
	@Autowired
	private WishlistService wishlistService;
	
	@GetMapping("/viewAll")
	public List<Wishlist> viewWishlist(@RequestParam String userId){
		return wishlistService.viewWishlist(userId);
	}
	
	@PostMapping("/addOne")
    public String addWishlist(@RequestBody Wishlist wish) {	
		return wishlistService.addWishlist(wish.getUserId(),wish.getGameId());
	}
	
	@DeleteMapping("/deleteOne")
	public String deleteWishlist(@RequestBody Wishlist wish) {
		return wishlistService.deleteWishlist(wish.getId());
	}
	

}
