package edu.icet.com.repository;

import edu.icet.com.model.dto.Book;
import edu.icet.com.model.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<BookEntity,Long> {

}
