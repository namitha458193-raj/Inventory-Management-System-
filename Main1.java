import java.util.ArrayList;
import java.util.Scanner;

class Product {
    int id;
    String name;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price:" + price);
        System.out.println();
    }
}

public class Main1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();
        int choice;

        do {

            System.out.println("\n===== Inventory Management =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Buy Product");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    products.add(new Product(id, name, quantity, price));

                    System.out.println("Product Added Successfully!");
                    break;

                case 2:
                    if (products.isEmpty()) {
                        System.out.println("No Products Available.");
                    } else {
                        for (Product p : products) {
                            p.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Product p : products) {
                        if (p.id == searchId) {
                            p.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID to Update: ");
                    int updateId = sc.nextInt();

                    found = false;

                    for (Product p : products) {
                        if (p.id == updateId) {
                            System.out.print("Enter New Quantity: ");
                            p.quantity = sc.nextInt();
                            System.out.print("Enter New Price: ");
                            p.price = sc.nextDouble();
                            System.out.println("Product Updated Successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Product ID to Delete: ");
                    int deleteId = sc.nextInt();

                    found = false;

                    for (int i = 0; i < products.size(); i++) {
                        if (products.get(i).id == deleteId) {
                            products.remove(i);
                            found = true;
                            System.out.println("Product Deleted Successfully!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 6:
                    sc.nextLine();

                    System.out.print("Enter Product Name to Buy: ");
                    String productName = sc.nextLine();

                    found = false;

                    for (Product p : products) {

                        if ((p.name).equalsIgnoreCase(productName)) {

                            found = true;

                            System.out.println("Available Quantity : " + p.quantity);
                            System.out.println("Price Per Product  : ₹" + p.price);

                            System.out.print("How many products do you want? ");
                            int buyQty = sc.nextInt();

                            if (buyQty <= p.quantity) {

                                double total = buyQty * p.price;
                                p.quantity -= buyQty;

                                System.out.println("\n========= BILL =========");
                                System.out.println("Product Name       : " + p.name);
                                System.out.println("Price Per Product  : ₹" + p.price);
                                System.out.println("Quantity Bought    : " + buyQty);
                                System.out.println("Total Amount       : ₹" + total);
                                System.out.println("Remaining Quantity : " + p.quantity);
                                System.out.println("========================");

                            } else {
                                System.out.println("Insufficient Quantity!");
                            }

                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product Not Found.");
                    }

                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while (choice != 7);

        sc.close();
    }
}