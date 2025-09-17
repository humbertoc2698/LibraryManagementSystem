public class Book {
    private int id;
    private String title;
    private String author;
    private int availableCopies;

    public Book(int id, String title, String author, int availableCopies){
        this.id = id;
        this.title = title;
        this.author = author;
        this.availableCopies = availableCopies;
    }

    public int getId(){
        return this.id;
    }

    public String getTitle(){
        return this.title;
    }

    public String getAuthor(){
        return this.author;
    }

    public int getAvailableCopies(){
        return availableCopies;
    }

    public void bookBorrowed(){
        if(this.availableCopies > 0){
            availableCopies--;
        }
    }

    public void bookReturned(){
        availableCopies++;
    }

    public String toString(){
        return "id: " + id +  " title: " + title + " author: " + author + " availableCopies: " + availableCopies;
    }
}
