import java.util.*;

class LibraryService {

    final String FILEPATH = "resources/books.json";
    private final JsonParseClass jsonParseClass = new JsonParseClass(FILEPATH);
    private ArrayList<Book> arrayOfBooks = jsonParseClass.getArrayOfBooks();

    private final Map<Integer, User> usersById = new HashMap<>();
    private final Map<Integer, Book> booksById = new HashMap<>();
    private final Map<Integer, Set<Integer>> activeLoans = new HashMap<>();
    int nextBookId = arrayOfBooks.size();
    int nextUserId = 1;

    public LibraryService(){}

    public ArrayList<Book> listBooks(){
        arrayOfBooks.addAll(booksById.values());
        return arrayOfBooks;
    }

    public Book searchBooks(String title){
        for(Book book : arrayOfBooks){
            if(book.getTitle().toLowerCase().equals(title.toLowerCase())){
                return book;
            }
        }
        return null;
    }


    public boolean borrowBook(String title){
        for(Book book : arrayOfBooks){
            if(book.getTitle().toLowerCase().equals(title.toLowerCase())){
                if(book.getAvailableCopies() > 0){
                    book.bookBorrowed();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean returnBook(String title){
        for(Book book : arrayOfBooks){
            if(book.getTitle().toLowerCase().equals(title.toLowerCase())){
                if(book.getAvailableCopies() > 0){
                    book.bookReturned();
                    return true;
                }
            }
        }
        return false;
    }

    public void addBook(String title, String author, int copies){
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title required");
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Author required");
        if (copies < 0) throw new IllegalArgumentException("Copies must be >= 0");
        int id = ++nextBookId;
        arrayOfBooks.add(new Book(id, title, author,copies));
    }

}
