package logical;

public class FirstDuplicate {

    public static void main(String[] args) {

        int a[] = {11, 22, 33, 44, 55, 33, 22, 11, 22};

        for (int i = 0; i < a.length; i++) {

            for (int j = i + 1; j < a.length; j++) {

                if (a[i] == a[j]) {

                    System.out.println("First Duplicate: " + a[i]);

                    return;
                }
            }
        }

        System.out.println("No Duplicate Found");
    }
}

