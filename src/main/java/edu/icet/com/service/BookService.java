package edu.icet.com.service;

import edu.icet.com.model.dto.Book;
import edu.icet.com.model.entity.BookEntity;
import edu.icet.com.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

 public void getAllDetails(){bookRepository.findAll();  }

    public void add(Book book){
        BookEntity bookEntity = new BookEntity(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPublisher(),
                book.getIsbn(),
                book.getCategory(),
                book.getAvailableCopies()

        );


        bookRepository.save(bookEntity);

        System.out.println("Succesfuly inserted");
//        System.out.println(bookRepository.findAll());
    }

    public List<Book> getAllBook(){
     List<BookEntity> books=bookRepository.findAll();
     List<Book> bookList = new ArrayList<>();

     for (BookEntity bookEntity : books){
         bookList.add(
                 new Book(
                         bookEntity.getId(),
                         bookEntity.getTitle(),
                         bookEntity.getAuthor(),
                         bookEntity.getPublisher(),
                         bookEntity.getIsbn(),
                         bookEntity.getCategory(),
                         bookEntity.getAvailableCopies()
                 )
         );
     }
     return bookList;
    }
}
