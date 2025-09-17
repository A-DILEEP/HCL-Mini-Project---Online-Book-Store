package com.example.bookstore.controller;

import com.example.bookstore.dto.BookDtos.*;
import com.example.bookstore.dto.PagedResponse;
import com.example.bookstore.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BookController {
  private final BookService service;
  
  public BookController(BookService service){ 
	  this.service = service; 
	  }

  @GetMapping("/books")
  public PagedResponse<BookDto> list(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size,
                                     @RequestParam(defaultValue = "title") String sort,
                                     @RequestParam(defaultValue = "asc") String dir,
                                     @RequestParam(required=false) String q,
                                     @RequestParam(required=false) String genre,
                                     @RequestParam(required=false) Boolean inStock){
    return service.list(page, size, sort, dir, q, genre, inStock);
  }

  @PostMapping("/admin/books")
  public ResponseEntity<BookDto> create(@Valid @RequestBody CreateRequest r){ 
	  return ResponseEntity.ok(service.create(r)); 
  }

  @DeleteMapping("/admin/books/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id){ 
	  service.delete(id); 
	  return ResponseEntity.noContent().build(); 
  }
}
