package com.example.bookstore.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class BookDtos {
  public static class BookDto { 
	  public Long id; 
	  
	  public String title; 
	  
	  public String author; 
	  
	  public String genre; 
	  
	  public double price;
	  
	  public boolean inStock; 
  }
  
  public static class CreateRequest { 
	  @NotBlank 
	  public String title;
	  
	  @NotBlank 
	  public String author;
	  
	  public String genre; 
	  
	  @Min(0) 
	  public double price; 
	  
	  public boolean inStock = true;
  }
}

