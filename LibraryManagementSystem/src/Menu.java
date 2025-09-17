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
                int choice = Integer.parseInt(scanner.nextLine());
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
                if(id > 0){
                    return id;
                } else {
                    System.out.println("Thats not a valid ID");
                }
            } catch (Exception e) {
                System.out.println("Thats not a valid ID");
            }
        }
    }

    public String askTitle(){
        System.out.println("Whats is the title?:");
        String title = scanner.nextLine().trim();
        return title;
    }

    public String askAuthor(){
        System.out.println("What is the authors name?:");
        String author = scanner.nextLine().trim();
        return author;
    }

    public int askCopies() {
        while (true) {
            System.out.println("How many copies are you adding?:");
            try {
                int copies = Integer.valueOf(scanner.nextLine());
                if (copies >= 0) {
                    return copies;
                } else {
                    System.out.println("Thats not a valid number of copies");
                }
            } catch (Exception e) {
                System.out.println("Thats not a valud number of copies");
            }
        }
    }

    public void showBooks(List<Book> books){
        if(  books == null ||  books.isEmpty() ){
            System.out.println("The List is Empty");
            return;
        }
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

    public int askFilter(String choice){
        int choiceFiltered = Integer.valueOf(choice.trim());
        if (choiceFiltered >= 0){
            return choiceFiltered;
        }
        return choiceFiltered;
    }
}