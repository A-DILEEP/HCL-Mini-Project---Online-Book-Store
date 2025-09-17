package com.example.bookstore.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "orders")
public class Order {
  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  private String sessionId;
  
  private double total;
  
  private Instant createdAt = Instant.now();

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
  
  public double getTotal() { 
	   return total; 
  }
  
  public void setTotal(double total) { 
	  this.total = total; 
  }
  
  public Instant getCreatedAt() { 
	  return createdAt; 
  }
  
  public void setCreatedAt(Instant createdAt) {
	  this.createdAt = createdAt; 
  }
}
