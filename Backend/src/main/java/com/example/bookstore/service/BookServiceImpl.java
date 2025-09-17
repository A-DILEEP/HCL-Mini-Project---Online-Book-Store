package com.example.bookstore.service;

import com.example.bookstore.dto.BookDtos.*;
import com.example.bookstore.dto.PagedResponse;
import com.example.bookstore.mapper.BookMapper;
import com.example.bookstore.model.Book;
import com.example.bookstore.repository.BookRepository;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class BookServiceImpl implements BookService {
  private final BookRepository repo;
  public BookServiceImpl(BookRepository repo){
	  this.repo = repo; 
  }

  @Override
  public PagedResponse<BookDto> list(int page, int size, String sort, String dir, String q, String genre, Boolean inStock) {
    Sort s = (sort==null||sort.isBlank()? Sort.by("title") : Sort.by(sort));
    s = ("desc".equalsIgnoreCase(dir)) ? s.descending() : s.ascending();
    
    Pageable pageable = PageRequest.of(Math.max(page,0), Math.min(Math.max(size,1), 100), s);

    Specification<Book> spec = (root, query, cb) -> {
      var predicates = new ArrayList<jakarta.persistence.criteria.Predicate>();
      if (q != null && !q.isBlank()) {
        var like = "%"+q.toLowerCase()+"%";
        predicates.add(cb.or(cb.like(cb.lower(root.get("title")), like), 
        		       cb.like(cb.lower(root.get("author")), like)));
      }
      if (genre != null && !genre.isBlank()) predicates.add(cb.equal(cb.lower(root.get("genre")), genre.toLowerCase()));
      
      if (Boolean.TRUE.equals(inStock)) predicates.add(cb.isTrue(root.get("inStock")));
      
      return cb.and(predicates.toArray(jakarta.persistence.criteria.Predicate[]::new));
    };

    Page<Book> pageRes = repo.findAll(spec, pageable);
    var resp = new PagedResponse<BookDto>();
    resp.content = pageRes.getContent().stream().map(BookMapper::toDto).toList();
    resp.page = pageRes.getNumber(); 
    resp.size = pageRes.getSize(); 
    resp.totalElements = pageRes.getTotalElements(); 
    resp.totalPages = pageRes.getTotalPages();
    return resp;
  }

  @Override 
  public BookDto create(CreateRequest r){
	  var b = new Book(); 
	  b.setTitle(r.title); 
	  b.setAuthor(r.author); 
	  b.setGenre(r.genre); 
	  b.setPrice(r.price); 
	  b.setInStock(r.inStock); 
	  return BookMapper.toDto(repo.save(b)); 
  }
  
  @Override 
  public void delete(Long id){ 
	  repo.deleteById(id); 
  }
}
