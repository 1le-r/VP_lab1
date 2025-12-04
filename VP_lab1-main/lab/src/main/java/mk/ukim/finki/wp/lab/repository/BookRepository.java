package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Book;

import java.util.List;
@Repository

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findAll();
    List<Book> searchBooks(String text, Double rating);

}
