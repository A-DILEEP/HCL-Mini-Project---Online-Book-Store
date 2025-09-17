package com.example.bookstore.config;

import com.example.bookstore.model.Book;
import com.example.bookstore.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataLoader {
  @Bean 
  CommandLineRunner load(BookRepository books){
    return args -> {
      if (books.count()==0){
        books.saveAll(List.of(
          mk("Clean Code","Robert C. Martin","Programming",29.99,true),
          mk("The Pragmatic Programmer","Andrew Hunt","Programming",34.50,true),
          mk("Effective Java","Joshua Bloch","Programming",39.90,true),
          mk("Dune","Frank Herbert","Sci-Fi",19.90,false),
          mk("Neuromancer","William Gibson","Sci-Fi",15.50,true)
        ));
      }
    }; }

  private Book mk(String t,String a,String g,double p,boolean s){ 
	  var b = new Book();
	  b.setTitle(t); 
	  b.setAuthor(a);
	  b.setGenre(g); 
	  b.setPrice(p); 
	  b.setInStock(s); 
	  return b; }
}
