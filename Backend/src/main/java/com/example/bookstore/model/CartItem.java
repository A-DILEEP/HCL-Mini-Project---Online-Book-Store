package com.example.bookstore.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_items")
public class CartItem {
  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  private String sessionId; 
  
  @ManyToOne(optional = false)
  private Book book;
  
  private int quantity;

  public Long getId() {
	  return id; 
  }
  
  public void setId(Long id) { 
	  this.id = id; 
  }
  
  public String getSessionId() { 
	  return sessionId; 
  }
  
  public void setSessionId(String sessionId) { 
	  this.sessionId = sessionId; 
  }
  
  public Book getBook() { 
	  return book; 
  }
  
  public void setBook(Book book) { 
	  this.book = book; 
  }
  
  public int getQuantity() { 
	  return quantity; 
  }
  
  public void setQuantity(int quantity) {
	  this.quantity = quantity; 
  }
}
