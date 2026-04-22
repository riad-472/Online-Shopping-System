import java.util.*;

class Product {

    private int id;
    private String name;
    private double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String toString() {
        return id + ". " + name + " - " + price;
    }
}

class User {
    protected String username;
    protected String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    boolean login(String u, String p) {
        return username.equals(u) && password.equals(p);
    }
}


class Customer extends User {
    Customer(String username, String password) {
        super(username, password);
    }

    void showWelcome() {
        System.out.println("Welcome, " + username);
    }
}

 
abstract class Payment {
    abstract void pay(double amount);
}

 
class CashPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid " + amount + " by Cash");
    }
}


class CardPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid " + amount + " by Card");
    }
}

class Cart {
    private ArrayList<Product> items = new ArrayList<>();

    void add(Product p) {
        items.add(p);
    }

    boolean isEmpty() {
        return items.isEmpty();
    }

    void showCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }
        System.out.println("\n--- Cart Items ---");
        for (Product p : items) {
            System.out.println(p);
        }
        System.out.println("Total = " + total());
    }

    double total() {
        double sum = 0;
        for (Product p : items) {
            sum += p.getPrice();
        }
        return sum;
    }

    void clear() {
        items.clear();
    }
}

public class Main {
    static ArrayList<Product> products = new ArrayList<>();

    static void showProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available");
            return;
        }
        System.out.println("\n--- Product List ---");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    static boolean duplicateId(int id) {
        for (Product p : products) {
            if (p.getId() == id) return true;
        }
        return false;
    }

    static Product findProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cart cart = new Cart();

        System.out.print("Set Customer Username: ");
        String user = sc.nextLine();
        System.out.print("Set Customer Password: ");
        String pass = sc.nextLine();

        Customer customer = new Customer(user, pass);

        System.out.println("\n=== Customer Login ===");
        System.out.print("Enter Username: ");
        String loginUser = sc.nextLine();
        System.out.print("Enter Password: ");
        String loginPass = sc.nextLine();

        if (!customer.login(loginUser, loginPass)) {
            System.out.println("Login Failed!");
            return;
        }

        customer.showWelcome();

        while (true) {
            System.out.println("\n===== Online Shopping System =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Add to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input!");
                continue;
            }

            if (choice == 1) {
                try {
                    System.out.print("Enter Product ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    if (duplicateId(id)) {
                        System.out.println("Product ID already exists!");
                        continue;
                    }

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = Double.parseDouble(sc.nextLine());

                    products.add(new Product(id, name, price));
                    System.out.println("Product added successfully!");
                } catch (Exception e) {
                    System.out.println("Invalid product input!");
                }

            } else if (choice == 2) {
                showProducts();

            } else if (choice == 3) {
                showProducts();
                if (products.isEmpty()) continue;

                try {
                    System.out.print("Enter Product ID to add: ");
                    int id = Integer.parseInt(sc.nextLine());

                    Product p = findProduct(id);
                    if (p != null) {
                        cart.add(p);
                        System.out.println("Added to cart!");
                    } else {
                        System.out.println("Product not found!");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input!");
                }

            } else if (choice == 4) {
                cart.showCart();

            } else if (choice == 5) {
                if (cart.isEmpty()) {
                    System.out.println("Cart is empty!");
                    continue;
                }

                double total = cart.total();
                System.out.println("Total Amount = " + total);
                System.out.println("1. Cash");
                System.out.println("2. Card");
                System.out.print("Choose payment method: ");

                int payChoice;
                try {
                    payChoice = Integer.parseInt(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("Invalid payment input!");
                    continue;
                }

                Payment payment;
                
                if (payChoice == 1) {
                    payment = new CashPayment();
                } else if (payChoice == 2) {
                    payment = new CardPayment();
                } else {
                    System.out.println("Invalid payment option!");
                    continue;
                }

                payment.pay(total);
                System.out.println("Order Successful!");
                cart.clear();

            } else if (choice == 6) {
                System.out.println("Thank you for using the system.");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}