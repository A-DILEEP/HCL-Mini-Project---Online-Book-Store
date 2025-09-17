package com.example.bookstore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class BookControllerIT {
  @Autowired 
  MockMvc mockMvc;
  
  @Autowired
  ObjectMapper om;

  @Test
  void list_default_page_ok() throws Exception {
    mockMvc.perform(get("/api/books")).andExpect(status().isOk()).andExpect(jsonPath("$.content").exists());
  }

  @Test
  void admin_create_open_ok() throws Exception {
    var req = Map.of("title","X","author","Y","genre","G","price",1.0,"inStock",true);
    mockMvc.perform(post("/api/admin/books").contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsString(req)))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.title").value("X"));
  }
}
