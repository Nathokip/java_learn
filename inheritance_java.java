class Book{
    String title;
    double price;

    public Book(String title,double price){
        this.title = title;
        this.price = price;

    }

    public void print_details(){
        System.out.println("Book title: " + title + " Price: " + price);
    }
}

public class inheritance_java {
    public static void main(String[] args){
        Book play = new Book("Doll's House", 670.00);
        Book motivational = new Book("Gifted hands", 600.00);

        play.print_details();
        motivational.print_details();
    }
    
   
}
