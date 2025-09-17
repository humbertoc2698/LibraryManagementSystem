import java.util.*;

class LibraryService {

    private final String FILEPATH = "resources/books.json";
    private final String USERFILEPATH = "resources/users.json";
    //private JsonParseClass jsonParseClass;
    //private ArrayList<Book> arrayOfBooks = jsonParseClass.getArrayOfBooks();

    private final Map<Integer, User> usersById = new HashMap<>();
    private final Map<Integer, Book> booksById = new HashMap<>();
    private final Map<Integer, Set<Integer>> activeLoans = new HashMap<>();
    int nextBookId = 1;
    int nextUserId = 1;

    public LibraryService(){
        var loader = new JsonParseClass(FILEPATH);
        for(Book book : loader.getArrayOfBooks()){
            booksById.put(book.getId(), book);
            if(book.getId() >= nextBookId){
                nextBookId = book.getId() + 1;
            }
        }
        var userLoader = new ParseUsers(USERFILEPATH);

    }

    public List<Book> listBooks(){
        return new ArrayList<>(booksById.values());
    }

    public Book searchBooks(String title){
        if (title.isBlank())
        for(Book book : booksById.values()){
            if(book.getTitle().equalsIgnoreCase(title)){
                return book;
            }
        }
        return null;
    }


    public boolean borrowBook(String title){
        for(Book book :  booksById.values()){
            if(book.getTitle().equalsIgnoreCase(title)){
                if(book.getAvailableCopies() > 0){
                    book.bookBorrowed();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean returnBook(String title){
        for(Book book : booksById.values()){
            if(book.getTitle().equalsIgnoreCase(title)){
                book.bookReturned();
                return true;
            }
        }
        return false;
    }

    public void addBook(String title, String author, int copies){
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title required");
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Author required");
        if (copies < 0) throw new IllegalArgumentException("Copies must be >= 0");
        int id = nextBookId++;
        booksById.put(id, new Book(id, title, author,copies));
        //listBooks().add(new Book(id, title, author,copies));
    }

}
