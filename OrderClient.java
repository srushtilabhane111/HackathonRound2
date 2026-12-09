
package analytical;

public class OrderClient {

    public static void main(String[] args) {

        OnlineOrder o = new OnlineOrder(
            101,
            "09-12-2026",
            2500.00,
            "Pune, Maharashtra"
        );

        o.display();
    }
}
