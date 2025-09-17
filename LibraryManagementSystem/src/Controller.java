public class Controller {
    private Menu menu;
    private LibraryService service;

    public Controller(Menu menu, LibraryService service)
    {
        this.menu = menu;
        this.service = service;
    }

    public void run(){
        while(true){
            menu.showMenu();
            int choice = menu.askChoice();
            System.out.println();
            switch(choice){
                case 0:
                    menu.showMessage("Bye!");
                    return;

                case 1:
                    handleListBooks();
                    System.out.println();
                    break;

                case 2:
                    handleSearchBooks();
                    System.out.println();
                    break;

                case 5:
                    handleBorrowBook();
                    break;

                case 6:
                    handleReturnBook();
                    break;

                case 7:
                    handleAddBook();
                    break;

                default:
                    System.out.println("The option you selected is not available");
            }
        }
    }

    // ---- Handlers: each does ask → service → show ----
    private void handleListBooks() {
        menu.showBooks(service.listBooks());
    }


    private void handleSearchBooks() {
        String title  = menu.askTitle();
        Book searchedBook = service.searchBooks(title);
        if(searchedBook != null){
            menu.showMessage("The book: " + searchedBook.getTitle() + " is available!\n");
            menu.showMessage("We currently have " + searchedBook.getAvailableCopies() + " copies available!");
        }else{
            menu.showMessage("Sorry the book: " + title + " is  not available!\n");
        }
    }

    private void handleRegisterUser() {
        // TODO: name/email prompts; → service.registerUser(...); → menu.showMessage/ show user
    }

    private void handleListUsers() {
        // TODO: service.listUsers(); → menu.showUsers(...)
    }

    private void handleBorrowBook() {
        // TODO: userId, bookId, days; → service.borrowItem(...);
        // catch domain exceptions and call menu.showError(msg)
        // on success: menu.showMessage("Borrowed!")
        String title  = menu.askTitle();
        Book searchedBook = service.searchBooks(title);
        if(service.borrowBook(title)){
            menu.showMessage("Book Borrowed!");
            menu.showMessage("We have " + searchedBook.getAvailableCopies() + " copies available");
        }else{
            menu.showMessage("Sorry we couldnt borrow the book");
        }
    }

    private void handleReturnBook() {
        // TODO: userId, bookId; → service.returnItem(...);
        String title  = menu.askTitle();
        Book searchedBook = service.searchBooks(title);
        if(service.returnBook(title)){
            menu.showMessage("Book returned!");
        }else{
            menu.showMessage("Sorry this book is not part of our library, you might add it");
        }
    }

    private void handleAddBook() {
        // TODO: title, author, copies; → service.addBook(...); → menu.showMessage / show book
        menu.showMessage("Adding Book...");
        String title = menu.askTitle();
        String author = menu.askAuthor();
        int copies = menu.askCopies();
        service.addBook(title,author,copies);
    }




}
