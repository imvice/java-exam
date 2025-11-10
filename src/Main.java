import java.time.LocalDate;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    Address address = new Address("USA", "New York", "Main St", 12);

    // create customers
    Customer vip = new Customer("Alice", "Smith", "alice@mail.com", address, CustomerType.VIP, null, null);
    Customer regular = new Customer("Bob", "Brown", "bob@mail.com", address, CustomerType.REGULAR, null, null);

    System.out.println("\n--- Customer Creation ---");
    System.out.println(vip);
    System.out.println(regular);

    // create items
    Item item1 = new Item("Laptop", 1000);
    Item item2 = new Item("Mouse", 50);
    Item item3 = new Item("Mouse", 60); // same name, different ID
    Item item4 = new Item("Keyboard", 100);

    System.out.println("\n--- Item Creation ---");
    System.out.println(item1);
    System.out.println(item2);
    System.out.println(item3);
    System.out.println(item4);

    // create valid VIP order
    Order vipOrder = new VipOrder("Alice Order", address, List.of(item1, item2), vip, PaymentType.CREDIT_CARD,
        LocalDate.now());
    System.out.println("\n--- VIP Order ---");
    System.out.println(vipOrder);

    // create valid Regular order
    Order regOrder = new RegularOrder("Bob Order", address, List.of(item4), regular, PaymentType.CASH, LocalDate.now());
    System.out.println("\n--- Regular Order ---");
    System.out.println(regOrder);

    // invalid VIP order (regular customer)
    System.out.println("\n--- Invalid VIP Order ---");
    try {
      Order badOrder = new VipOrder("Bad Order", address, List.of(item1), regular, PaymentType.CHECK, LocalDate.now());
      System.out.println(badOrder);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }

    // check favorites behavior
    System.out.println("\n--- Favorites After Orders ---");
    System.out.println("VIP favorites: " + vip.getFavorites());
    System.out.println("Regular favorites: " + regular.getFavorites());

    // add duplicate (same name) → should skip
    vip.addItemToFavorites(item3);
    // add new item → should add
    vip.addItemToFavorites(item4);
    System.out.println("VIP favorites after manual adds: " + vip.getFavorites());

    // remove existing and non-existing items
    vip.removeItemFromFavorites(item4);
    vip.removeItemFromFavorites(new Item("Nonexistent", 0));

    // gift system
    System.out.println("\n--- Gift System ---");
    vip.takeGift(new Gift());
    vip.openGift();
    regular.openGift(); // should print "No gift to open"

    // test max discount (50%)
    Customer vip2 = new Customer("Charlie", "Gold", "charlie@mail.com", address, CustomerType.VIP, 0.5, null);
    Order halfOffOrder = new VipOrder("Half Off", address, List.of(item1, item4), vip2, PaymentType.CREDIT_CARD,
        LocalDate.now());
    System.out.println("\n--- 50% Discount VIP ---");
    System.out.println(halfOffOrder);
  }
}
