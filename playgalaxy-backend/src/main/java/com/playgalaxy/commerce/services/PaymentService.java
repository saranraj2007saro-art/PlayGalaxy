package com.playgalaxy.commerce.services;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.playgalaxy.commerce.models.Payment;
import com.playgalaxy.commerce.repos.PaymentRepo;

@Service
public class PaymentService {
	@Autowired
	private PaymentRepo payRepo;
	
	
	
	public String buyGame(String userId,String gameId,double amound) {
		
		
		String payId = "ORD-" + UUID.randomUUID()
                                              .toString()
                                              .substring(0, 8)
                                              .toUpperCase();
		  
		String time = LocalDateTime.now(ZoneId.of("Asia/Kolkata"))
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
		
	    String status ="pending";
		
	    Payment newPay=new Payment(payId,userId,gameId,amound,status,time);
		  
		payRepo.save(newPay);
		
		return "Succesfully your purchase";
		   
	}
	
	
	
	
	
//	public  List<List<String>> viewHistory(String userId,){
//		
//		
//		return payRepo.viewHistory(userId , );
//	}
}
