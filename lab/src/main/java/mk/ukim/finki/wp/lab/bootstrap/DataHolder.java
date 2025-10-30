package mk.ukim.finki.wp.lab.bootstrap;
import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import org.springframework.stereotype.Component;



import java.util.ArrayList;
import java.util.List;

@Component

public class DataHolder {

    public static List<Book> books = new ArrayList<>(10);
    public static List<BookReservation> reservations = new ArrayList<>();


    @PostConstruct
    public void init(){

        books.add(new Book("title1", "geanre1",1));
        books.add(new Book("title2", "geanre2",2));
        books.add(new Book("title3", "geanre3",3));
        books.add(new Book("title4", "geanre4",4));
        books.add(new Book("title5", "geanre5",5));
        books.add(new Book("title6", "geanre6",6));
        books.add(new Book("title7", "geanre7",7));
        books.add(new Book("title8", "geanre8",8));
        books.add(new Book("title9", "geanre9",9));
        books.add(new Book("title10", "geanre10",10));
    }

}
