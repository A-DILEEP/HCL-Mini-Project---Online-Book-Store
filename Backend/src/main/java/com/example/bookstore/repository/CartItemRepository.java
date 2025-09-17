package com.example.bookstore.repository;

import com.example.bookstore.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
  List<CartItem> findBySessionId(String sessionId);
  CartItem findBySessionIdAndBook_Id(String sessionId, Long bookId);
}
