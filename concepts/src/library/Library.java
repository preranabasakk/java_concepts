package library;

import java.util.ArrayList;

public class Library{
    private  String name;
    private   ArrayList<Book> book= new ArrayList<>();
    public Library(String name){
        this.name=name;
    }
    public void addBook(Book b){
        book.add(b);
    }
    public void displayBook(){
        for(Book b :book)
 System.out.println(b.getTitle()+b.getPrice()+b.authorName());



    }

}