
package analytical2;

import java.util.ArrayList;

public class DVD implements LibraryItem {

    ArrayList<String> dvds = new ArrayList<>();

   
    public void addItem(String item) {

        dvds.add(item);

        System.out.println(item + " DVD Added");
    }

   
    public void searchItem(String item) {

        for (String d : dvds) {

            if (d.equalsIgnoreCase(item)) {

                System.out.println("DVD Found: " + d);
                return;
            }
        }

        System.out.println("DVD Not Found");
    }

   
    public void removeItem(String item) {

        if (dvds.remove(item)) {

            System.out.println(item + " DVD Removed");

        } else {

            System.out.println("DVD Not Found");
        }
    }

   
    public void display() {

        System.out.println("DVD List: " + dvds);
    }
}
