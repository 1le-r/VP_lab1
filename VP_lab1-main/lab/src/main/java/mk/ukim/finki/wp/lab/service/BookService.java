@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> listAll() {
        return bookRepository.findAll();
    }

    public Book findById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book save(String title, String isbn, Integer year, Author author) {
        Book book = new Book(null, title, isbn, year, author);
        return bookRepository.save(book);
    }

    public Book edit(Long id, String title, String isbn, Integer year, Author author) {
        Book book = findById(id);
        book.setTitle(title);
        book.setIsbn(isbn);
        book.setYear(year);
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    public List<Book> findByAuthor(Long authorId) {
        return bookRepository.findAllByAuthor_Id(authorId);
    }
}
