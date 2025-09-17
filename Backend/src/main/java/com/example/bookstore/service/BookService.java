package com.example.bookstore.service;

import org.springframework.stereotype.Service;

import com.example.bookstore.dto.BookDtos.*;
import com.example.bookstore.dto.PagedResponse;

@Service
public interface BookService {
  PagedResponse<BookDto> list(int page, int size, String sort, String dir, String q, String genre, Boolean inStock);
  BookDto create(CreateRequest req);
  void delete(Long id);
}
