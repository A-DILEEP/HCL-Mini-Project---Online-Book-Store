package com.example.bookstore.dto;

import java.util.List;

public class CartDtos {
  public static class AddItemRequest { 
	  public Long bookId; 
	  
	  public int quantity; 
  }
  
  public static class CartItemDto { 
	  public Long id;
	  
	  public Long bookId;
	  
	  public String title; 
	  
	  public int quantity; 
	  
	  public double price; 
  }
  
  public static class CartResponse { 
	  public java.util.List<CartItemDto> items; 
	  
	  public double total; 
  }
}
