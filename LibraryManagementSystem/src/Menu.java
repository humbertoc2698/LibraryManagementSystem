import java.util.*;

public class Menu {
    private int MIN_OPTION = 0;
    private int MAX_OPTION = 7;
    Scanner scanner = new Scanner(System.in);

    public Menu() {
    }

    public void showMenu() {
        System.out.println("================= Library System =================");
        System.out.println("1) List All Books");
        System.out.println("2) Search books by title");
        System.out.println("3) Register user");
        System.out.println("4) List all users");
        System.out.println("5) Borrow a Book");
        System.out.println("6) Return a Book");
        System.out.println("7) Add a new book");
        System.out.println("0) Exit");
    }

    public int askChoice() {
        while (true) {
            System.out.println("Choose an Option: ");
            try {
                int choice = Integer.valueOf(scanner.nextLine());
                if (choice >= MIN_OPTION && choice <= MAX_OPTION) {
                    return choice;
                } else {
                    System.out.printf("Enter an Option between %d and %d" + "\n\n", MIN_OPTION, MAX_OPTION);
                }
            } catch (Exception e) {
                System.out.println("Enter a valid option \n");
            }
        }
    }

    public int askId() {
        while (true) {
            System.out.println("What is the ID?");
            try {
                int id = Integer.valueOf(scanner.nextLine());
                return id;
            } catch (Exception e) {
                System.out.println("Thats not a valid ID");
            }
        }
    }

    public String askTitle(){
        System.out.println("Whats is the title?:");
        String title = scanner.nextLine();
        return title;
    }

    public String askAuthor(){
        System.out.println("What is the authors name?:");
        String author = scanner.nextLine();
        return author;
    }

    public int askCopies(){
        System.out.println("How many copies are you adding?:");
        int copies = Integer.valueOf(scanner.nextLine());
        return copies;
    }

    public void showBooks(List<Book> books){
        for(Book book : books){
            System.out.println(book);
        }
    }

    public void showMessage(String message){
        System.out.println(message);
    }

    public void showError(String message){
        System.out.println("Error: " + message);
    }
}