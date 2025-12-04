package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Book;

import java.util.ArrayList;
import java.util.List;

public class InMemoryBookRepository implements BookRepository{

    @Override
    public List<Book> findAll() {
        return DataHolder.books;
    }

    @Override
    public List<Book> searchBooks(String text, Double rating) {

        List<Book> novalista = new ArrayList<>(10);

        for(Book book : DataHolder.books){
            if(book.getTitle().toLowerCase().equals(text) && book.getAverageRating()==rating){
                novalista.add(book);
            }
        }

        return novalista;
    }
}
