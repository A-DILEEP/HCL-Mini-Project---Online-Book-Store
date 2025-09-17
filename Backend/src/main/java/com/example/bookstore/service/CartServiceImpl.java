package com.example.bookstore.service;

import com.example.bookstore.dto.CartDtos.*;
import com.example.bookstore.model.*;
import com.example.bookstore.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {
	
  private final BookRepository books; 
  private final CartItemRepository carts; 
  private final OrderRepository orders;
  
  public CartServiceImpl(BookRepository b, CartItemRepository c, OrderRepository o){ 
	  this.books=b; this.carts=c; this.orders=o; 
  }

  @Override
  public CartResponse getCart(String sessionId){ 
	  return toResponse(sessionId); 
  }

  @Override @Transactional
  public CartResponse addItem(String sessionId, Long bookId, int quantity){
    var book = books.findById(bookId).orElseThrow();
    if (quantity <= 0) quantity = 1;
    CartItem item = carts.findBySessionIdAndBook_Id(sessionId, bookId);
    if (item == null){ 
    	item = new CartItem(); 
    	item.setSessionId(sessionId); 
    	item.setBook(book); 
    	item.setQuantity(quantity); 
    }
    else {
    	item.setQuantity(item.getQuantity() + quantity); 
    }
    carts.save(item);
    return toResponse(sessionId);
  }

  @Override 
  @Transactional
  public CartResponse removeItem(String sessionId, Long itemId){
	  carts.deleteById(itemId); 
	  return toResponse(sessionId); 
  }

  @Override 
  @Transactional
  public Long checkout(String sessionId){
    var items = carts.findBySessionId(sessionId);
    if (items.isEmpty()) throw new IllegalArgumentException("Cart is empty");
    double total = items.stream().mapToDouble(i -> i.getBook().getPrice() * i.getQuantity()).sum();
    var order = new Order();
    order.setSessionId(sessionId); 
    order.setTotal(total); 
    orders.save(order);
    carts.deleteAll(items);
    return order.getId();
  }

  private CartResponse toResponse(String sessionId){
    var list = carts.findBySessionId(sessionId);
    var resp = new CartResponse();
    resp.items = list.stream().map(ci -> {
      var d = new CartItemDto(); 
      d.id = ci.getId(); 
      d.bookId = ci.getBook().getId(); 
      d.title = ci.getBook().getTitle(); 
      d.quantity = ci.getQuantity(); 
      d.price = ci.getBook().getPrice(); 
      return d; 
      }).collect(Collectors.toList());
    resp.total = resp.items.stream().mapToDouble(i -> i.price * i.quantity).sum();
    return resp;
  }
}
