package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.BookReservation;
import mk.ukim.finki.wp.lab.repository.BookReservationRepository;

public class BookReservationServiceImpl implements BookReservationService {

    public final BookReservationRepository bookReservationRepository;

    public BookReservationServiceImpl(BookReservationRepository bookReservationRepository) {
        this.bookReservationRepository = bookReservationRepository;
    }


    @Override
    public BookReservation placeReservation(String bookTitle, String readerName, String readerAddress, int numberOfCopies) {
        BookReservation newReservation=new BookReservation(bookTitle,readerName,readerAddress, (long) numberOfCopies);

        return bookReservationRepository.save(newReservation);
    }
}
