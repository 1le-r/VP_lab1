@Controller
@RequiredArgsConstructor
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    @GetMapping
    public String getBooksPage(Model model) {
        model.addAttribute("books", bookService.listAll());
        return "listBooks";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("authors", authorService.findAll());
        return "book-form";
    }

    @PostMapping("/add")
    public String saveBook(@RequestParam String title,
                           @RequestParam String isbn,
                           @RequestParam Integer year,
                           @RequestParam Long authorId) {

        Author author = authorService.findById(authorId);
        bookService.save(title, isbn, year, author);

        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findById(id));
        model.addAttribute("authors", authorService.findAll());
        return "book-form";
    }

    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable Long id,
                             @RequestParam String title,
                             @RequestParam String isbn,
                             @RequestParam Integer year,
                             @RequestParam Long authorId) {

        Author author = authorService.findById(authorId);
        bookService.edit(id, title, isbn, year, author);

        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/books";
    }
}
