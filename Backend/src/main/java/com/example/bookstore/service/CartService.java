package com.example.bookstore.service;

import org.springframework.stereotype.Service;

import com.example.bookstore.dto.CartDtos.*;

@Service
public interface CartService {
  CartResponse getCart(String sessionId);
  CartResponse addItem(String sessionId, Long bookId, int quantity);
  CartResponse removeItem(String sessionId, Long itemId);
  Long checkout(String sessionId);
}
