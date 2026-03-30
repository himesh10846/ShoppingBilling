import java.util.Scanner;

class User {
    int userId;
    String userName;
}

class Product {
    String productName;
    double price;
    int quantity;

    double total() {
        return price * quantity;
    }
}

public class ShoppingBilling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        User u = new User();
        Product p = new Product();

        System.out.print("Enter User ID: ");
        u.userId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter User Name: ");
        u.userName = sc.nextLine();

        System.out.print("Enter Product Name: ");
        p.productName = sc.nextLine();

        System.out.print("Enter Price: ");
        p.price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        p.quantity = sc.nextInt();

        System.out.println("User ID: " + u.userId);
        System.out.println("User Name: " + u.userName);
        System.out.println("Product: " + p.productName);
        System.out.println("Total: " + p.total());

        sc.close();
    }
}
