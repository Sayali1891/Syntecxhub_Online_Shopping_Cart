import java.util.*;

public class ShoppingCartApp {

    static class Item {
        String name;
        double price;

        Item(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    static ArrayList<Item> availableItems = new ArrayList<>();
    static HashMap<String, Integer> cart = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initializeItems();

        while (true) {
            System.out.println("\n===== 🛒 Online Shopping Cart =====");
            System.out.println("1. View Items");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Remove Item from Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewItems();
                    break;
                case 2:
                    addToCart(sc);
                    break;
                case 3:
                    viewCart();
                    break;
                case 4:
                    removeFromCart(sc);
                    break;
                case 5:
                    checkout();
                    break;
                case 6:
                    System.out.println("Thanks for shopping! 👋");
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }

    static void initializeItems() {
        availableItems.add(new Item("Laptop", 65000));
        availableItems.add(new Item("Mobile", 25000));
        availableItems.add(new Item("Headphones", 1500));
        availableItems.add(new Item("Keyboard", 1200));
        availableItems.add(new Item("Mouse", 700));
    }

    static void viewItems() {
        System.out.println("\n📦 Available Items:");
        for (int i = 0; i < availableItems.size(); i++) {
            Item item = availableItems.get(i);
            System.out.println((i + 1) + ". " + item.name + " - ₹" + item.price);
        }
    }

    static void addToCart(Scanner sc) {
        viewItems();
        System.out.print("\nEnter item number: ");
        int itemNo = sc.nextInt();

        if (itemNo < 1 || itemNo > availableItems.size()) {
            System.out.println("❌ Invalid item number!");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        Item selectedItem = availableItems.get(itemNo - 1);
        cart.put(selectedItem.name, cart.getOrDefault(selectedItem.name, 0) + qty);

        System.out.println("✅ Added " + qty + " " + selectedItem.name + "(s) to cart.");
    }

    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("\n🛒 Your cart is empty!");
            return;
        }

        System.out.println("\n🛍️ Your Cart:");
        double total = 0;

        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            String itemName = entry.getKey();
            int qty = entry.getValue();
            double price = getItemPrice(itemName);
            double subtotal = price * qty;
            total += subtotal;

            System.out.println(itemName + " x " + qty + " = ₹" + subtotal);
        }

        System.out.println("-----------------------------");
        System.out.println("Total: ₹" + total);
    }

    static void removeFromCart(Scanner sc) {
        if (cart.isEmpty()) {
            System.out.println("❌ Cart is empty!");
            return;
        }

        System.out.print("Enter item name to remove: ");
        sc.nextLine(); // consume newline
        String itemName = sc.nextLine();

        if (cart.containsKey(itemName)) {
            cart.remove(itemName);
            System.out.println("✅ Item removed from cart.");
        } else {
            System.out.println("❌ Item not found in cart.");
        }
    }

    static double getItemPrice(String name) {
        for (Item item : availableItems) {
            if (item.name.equalsIgnoreCase(name)) {
                return item.price;
            }
        }
        return 0;
    }

    static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("❌ Your cart is empty!");
            return;
        }

        viewCart();
        System.out.println("🎉 Checkout complete! Thank you for your purchase.");
        cart.clear();
    }
}
