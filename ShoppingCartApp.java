import java.util.*;
import java.io.*;

class User {
    private String username;
    private String password;
    private String phone;

    public User(String username, String password, String phone) {
        this.username = username;
        this.password = password;
        this.phone = phone;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }
}

class LoginSystem {

    private List<User> users = new ArrayList<>();
    private final String FILE_NAME = "users.txt";

    public LoginSystem() {
        loadUsers();
    }

    private void loadUsers() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) file.createNewFile();

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3)
                    users.add(new User(data[0], data[1], data[2]));
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error loading users.");
        }
    }

    private void saveUser(String username, String password, String phone) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true));
            bw.write(username + "," + password + "," + phone);
            bw.newLine();
            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving user.");
        }
    }

    public String register(String username, String password, String phone) {

        if (phone.length() != 10) {
            return "PHONE_INVALID";
        }

        for (User user : users) {

            if (user.getUsername().equals(username)) {
                return "USERNAME_EXISTS";
            }

            if (user.getPhone().equals(phone)) {
                return "PHONE_EXISTS";
            }
        }

        users.add(new User(username, password, phone));
        saveUser(username, password, phone);
        return "SUCCESS";
    }

    public boolean login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) &&
                user.getPassword().equals(password))
                return true;
        }
        return false;
    }
}

class Product {
    private int id;
    private String name;
    private String category;
    private double price;

    public Product(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public int getId() { return id; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getName() { return name; }

    public void display() {
        System.out.println("ID: " + id + " | " + name + " | ₹" + price);
    }
}

class CartItem {
    Product product;
    int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotal() {
        return product.getPrice() * quantity;
    }

    public void display() {
        System.out.println(product.getName() +
                " | Qty: " + quantity +
                " | ₹" + getTotal());
    }
}

class ShoppingCart {
    private List<CartItem> cart = new ArrayList<>();
    private String username;
    private final String ORDER_FILE = "orders.txt";

    public ShoppingCart(String username) {
        this.username = username;
    }

    public void add(Product product, int qty) {
        cart.add(new CartItem(product, qty));
        System.out.println("Added to cart!");
    }

    public void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        double total = 0;
        for (CartItem item : cart) {
            item.display();
            total += item.getTotal();
        }
        System.out.println("Total Bill: ₹" + total);
    }

    public void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        double total = 0;
        StringBuilder order = new StringBuilder();

        for (CartItem item : cart) {
            total += item.getTotal();
            order.append(item.product.getName())
                 .append(" x ")
                 .append(item.quantity)
                 .append(", ");
        }

        order.append("Total: ₹").append(total);

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ORDER_FILE, true));
            bw.write(username + "," + order.toString());
            bw.newLine();
            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving order!");
        }

        cart.clear();
        System.out.println("Checkout successful!");
    }

    public void viewOrderHistory() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(ORDER_FILE));
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", 2);

                if (data[0].equals(username)) {
                    System.out.println(data[1]);
                    found = true;
                }
            }

            br.close();

            if (!found)
                System.out.println("No orders yet!");

        } catch (Exception e) {
            System.out.println("Error reading order history!");
        }
    }
}

public class ShoppingCartApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LoginSystem login = new LoginSystem();
        List<Product> products = new ArrayList<>();

        int id = 1;

        products.add(new Product(id++, "T-Shirt", "Clothes", 800));
        products.add(new Product(id++, "Jeans", "Clothes", 1800));
        products.add(new Product(id++, "Jacket", "Clothes", 3000));
        products.add(new Product(id++, "Kurti", "Clothes", 900));
        products.add(new Product(id++, "Hoodie", "Clothes", 2000));

        products.add(new Product(id++, "Laptop", "Electronics", 60000));
        products.add(new Product(id++, "Mobile", "Electronics", 22000));
        products.add(new Product(id++, "Tablet", "Electronics", 18000));
        products.add(new Product(id++, "Headphones", "Electronics", 2500));
        products.add(new Product(id++, "Smart Watch", "Electronics", 7000));

        products.add(new Product(id++, "Rice (5kg)", "Grocery", 300));
        products.add(new Product(id++, "Milk (1L)", "Grocery", 60));
        products.add(new Product(id++, "Eggs (12)", "Grocery", 90));
        products.add(new Product(id++, "Oil (1L)", "Grocery", 150));
        products.add(new Product(id++, "Sugar (1kg)", "Grocery", 50));

        products.add(new Product(id++, "Java Programming", "Books", 500));
        products.add(new Product(id++, "Python Basics", "Books", 400));
        products.add(new Product(id++, "DBMS", "Books", 600));
        products.add(new Product(id++, "OS Concepts", "Books", 700));
        products.add(new Product(id++, "CN", "Books", 750));

        products.add(new Product(id++, "Cricket Bat", "Sports", 1500));
        products.add(new Product(id++, "Football", "Sports", 800));
        products.add(new Product(id++, "Badminton Racket", "Sports", 1200));
        products.add(new Product(id++, "Yoga Mat", "Sports", 900));
        products.add(new Product(id++, "Dumbbells", "Sports", 1800));

        while (true) {

            System.out.println("\n===== ONLINE SHOP =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int option = sc.nextInt();
            sc.nextLine();

            if (option == 1) {
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();
                System.out.print("Phone Number: ");
                String ph = sc.nextLine();

                String result = login.register(u, p, ph);

                if (result.equals("USERNAME_EXISTS"))
                    System.out.println("Username already exists!");
                else if (result.equals("PHONE_EXISTS"))
                    System.out.println("Phone number already registered!");
                else if (result.equals("PHONE_INVALID"))
                    System.out.println("Invalid phone number! Must be 10 digits.");
                else
                    System.out.println("Registration successful!");
            }

            else if (option == 2) {
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();

                if (!login.login(u, p)) {
                    System.out.println("Invalid login!");
                    continue;
                }

                System.out.println("Login successful!");
                ShoppingCart cart = new ShoppingCart(u);

                while (true) {

                    System.out.println("\n1. View All Products");
                    System.out.println("2. View by Category");
                    System.out.println("3. Add to Cart");
                    System.out.println("4. View Cart");
                    System.out.println("5. Checkout");
                    System.out.println("6. Order History");
                    System.out.println("7. Logout");

                    int choice = sc.nextInt();

                    switch (choice) {

                        case 1:
                            for (Product pdt : products)
                                pdt.display();
                            break;

                        case 2:
                            System.out.println("\nCategories: Clothes, Electronics, Grocery, Books, Sports");
                            sc.nextLine();
                            String cat = sc.nextLine();

                            boolean foundCat = false;
                            for (Product pdt : products) {
                                if (pdt.getCategory().equalsIgnoreCase(cat)) {
                                    pdt.display();
                                    foundCat = true;
                                }
                            }

                            if (!foundCat)
                                System.out.println("Invalid Category!");
                            break;

                        case 3:
                            System.out.print("Enter Product ID: ");
                            int pid = sc.nextInt();
                            System.out.print("Quantity: ");
                            int qty = sc.nextInt();

                            boolean found = false;
                            for (Product pdt : products) {
                                if (pdt.getId() == pid) {
                                    cart.add(pdt, qty);
                                    found = true;
                                    break;
                                }
                            }

                            if (!found)
                                System.out.println("Invalid Product ID!");
                            break;

                        case 4:
                            cart.viewCart();
                            break;

                        case 5:
                            cart.checkout();
                            break;

                        case 6:
                            cart.viewOrderHistory();
                            break;

                        case 7:
                            System.out.println("Logged out!");
                            break;

                        default:
                            System.out.println("Invalid option!");
                    }

                    if (choice == 7)
                        break;
                }
            }

            else if (option == 3) {
                System.out.println("Thank you!");
                break;
            }
        }
    }
}