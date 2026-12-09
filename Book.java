package analytical2;

import java.util.ArrayList;


public class Book implements LibraryItem {

    ArrayList<String> books = new ArrayList<>();

   
    public void addItem(String item) {

        books.add(item);

        System.out.println(item + " Book Added");
    }

    
    public void searchItem(String item) {

        for (String b : books) {

            if (b.equalsIgnoreCase(item)) {

                System.out.println("Book Found: " + b);
                return;
            }
        }

        System.out.println("Book Not Found");
    }

  
    public void removeItem(String item) {

        if (books.remove(item)) {

            System.out.println(item + " Book Removed");

        } else {

            System.out.println("Book Not Found");
        }
    }

   
    public void display() {

        System.out.println("Book List: " + books);
    }
}



