package com.example.bookstore.mapper;

import com.example.bookstore.dto.BookDtos.BookDto;
import com.example.bookstore.model.Book;


public class BookMapper {
  public static BookDto toDto(Book b){
    var d = new BookDto();
    d.id=b.getId(); 
    d.title=b.getTitle(); 
    d.author=b.getAuthor(); 
    d.genre=b.getGenre(); 
    d.price=b.getPrice(); 
    d.inStock=b.isInStock();
    return d;
  }
}
