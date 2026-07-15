package library;

public class Book {
    private String title;
    private int price;
    private Author author;

    public Book(String title,int price,Author author){
        this.title=title;
        this.price=price;
        this.author=author;
    }
    public String getTitle(){
        return title;
    }
    public int getPrice(){
        return price;
    }
    public String authorName() {
       return (author.getName());
    }

}
