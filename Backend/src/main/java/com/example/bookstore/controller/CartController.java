package com.example.bookstore.controller;

import com.example.bookstore.dto.CartDtos.*;
import com.example.bookstore.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {
  private final CartService carts;
  public CartController(CartService carts){ 
	  this.carts = carts; 
  }

  @GetMapping
  public CartResponse get(HttpSession session){ 
	  return carts.getCart(session.getId());
  }

  @PostMapping
  public CartResponse add(HttpSession session, @RequestBody AddItemRequest req){ 
	  return carts.addItem(session.getId(), req.bookId, req.quantity);
  }

  @DeleteMapping("/{itemId}")
  public CartResponse remove(HttpSession session, @PathVariable Long itemId){ 
	  return carts.removeItem(session.getId(), itemId);
  }

  @PostMapping("/checkout")
  public ResponseEntity<Long> checkout(HttpSession session){ 
	  return ResponseEntity.ok(carts.checkout(session.getId())); 
  }
}
