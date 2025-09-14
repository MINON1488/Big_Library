package Book;



public class Book {
    private final String title;
    private final String author;
    private final int year;
    private  boolean status;

    public Book(String title, String author, int year, String title1, String author1, int year1){

        this.title = title;
        this.author = author;
        this.year = year;
        this.status = status;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public int getYear(){
        return year;
    }
    public boolean getstatus(){
        return status;
    }
    public void setstatus(boolean status){
        this.status = status;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", year=" + year +
                ", status=" + status +
                '}';
    }
}
