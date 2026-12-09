package logical;

public class Generate_series {


    public static void main(String[] args) {

        int start = 200;

        for (int i = 1; i <= 3; i++) {

            int num = start;

            for (int j = 1; j <= i + 2; j++) {

                System.out.print(num + " ");

                num = num + start;
            }

            System.out.println();

            start = start + 100;
        }
    }
}



