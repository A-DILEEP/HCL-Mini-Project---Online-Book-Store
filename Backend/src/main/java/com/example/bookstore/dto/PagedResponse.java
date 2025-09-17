package com.example.bookstore.dto;

import java.util.List;

public class PagedResponse<T> {
  public java.util.List<T> content;
  
  public int page;
  
  public int size;
  
  public long totalElements;
  
  public int totalPages;
}
