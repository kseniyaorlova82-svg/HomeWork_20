import java.io.*;
import java.util.ArrayList;

public class MainProductInput {

    public static void main(String[] args) {

        ArrayList<Product> products =
                new ArrayList<>();

        int count = getNumberProducts();

        for (int i = 0; i < count; i++) {
            Product p = getProduct();
            products.add(p);
        }

        printLists(products);
    }

    private static void printLists(ArrayList<Product> products) {
        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static int getNumberProducts() {

        InputStreamReader is =
                new InputStreamReader(System.in);
        BufferedReader br =
                new BufferedReader(is);

        int count = 0;

        try {
            System.out.print("enter number products >>>>");
            String str = br.readLine();
            count = Integer.parseInt(str);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        return count;
    }

    private static Product getProduct() {

        InputStreamReader is =
                new InputStreamReader(System.in);
        BufferedReader br =
                new BufferedReader(is);

        Product product = null;

        try {

            System.out.print("enter name >>>>");
            String name = br.readLine();

            System.out.print("enter code >>>>");
            String str = br.readLine();
            int code = Integer.parseInt(str);

            System.out.print("enter price >>>>");
            str = br.readLine();
            double price = Double.parseDouble(str);

            product = new Product(name, code, price);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        return product;
    }
}
