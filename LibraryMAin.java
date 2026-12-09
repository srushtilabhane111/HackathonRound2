package analytical2;

public class LibraryMAin {


    public static void main(String[] args) {

       
        Book b = new Book();

        System.out.println("----- BOOK OPERATIONS -----");

        b.addItem("Java");
        b.addItem("Python");
        b.addItem("SQL");

        b.display();

        b.searchItem("Python");

        b.removeItem("SQL");

        b.display();


        
        DVD d = new DVD();

        System.out.println("\n----- DVD OPERATIONS -----");

        d.addItem("Avengers");
        d.addItem("Iron Man");
        d.addItem("Spider Man");

        d.display();

        d.searchItem("Iron Man");

        d.removeItem("Spider Man");

        d.display();
    }
}



