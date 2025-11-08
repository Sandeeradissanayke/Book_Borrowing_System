package edu.icet.com.controller;

import edu.icet.com.model.dto.Book;
import edu.icet.com.model.entity.BookEntity;
import edu.icet.com.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {

    @Autowired
    BookService bookService;

    @GetMapping
    public String getAuthor(){
        System.out.println("Martin Wikramasinghe");
        return "Martin Wikramasinghe";
    }

    @GetMapping("/{author}")
    public String getAuthor(@PathVariable String author){
        System.out.println(author);
        return author;
    }

    @PostMapping
    public void add(@RequestBody Book book){
      // System.out.println(book);
        bookService.add(book);

    }
    @GetMapping("/All")
    public List<Book> getAll(){
        return bookService.getAllBook();
    }
}
