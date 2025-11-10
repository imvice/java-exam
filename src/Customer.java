import java.util.ArrayList;
import java.util.List;

public class Customer {
  public static final double DEFAULT_VIP_DISCOUNT = 0.10;
  private static int counter = 1;
  private final int id;
  private final List<Item> favorites;
  private String firstName, lastName, email;
  private Address address;
  private CustomerType customerType;
  private Double discount;
  private Giftable gift;

  public Customer(String firstName, String lastName, String email, Address address, CustomerType customerType,
      Double discount, List<Item> favorites) {
    this.id = counter++;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.address = address;
    this.customerType = customerType;
    setDiscount(discount);
    if (favorites == null) {
      this.favorites = new ArrayList<>();
    } else {
      this.favorites = favorites;
    }
  }

  public int getId() {
    return id;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public Address getAddress() {
    return address;
  }

  public void setAddress(Address address) {
    this.address = address;
  }

  public CustomerType getCustomerType() {
    return customerType;
  }

  public void setCustomerType(CustomerType t) {
    this.customerType = t;
    if (t == CustomerType.REGULAR) {
      this.discount = null;
    } else if (this.discount == null) {
      this.discount = DEFAULT_VIP_DISCOUNT;
    }
  }

  public Double getDiscount() {
    return discount;
  }

  public final void setDiscount(Double discount) {
    if (customerType == CustomerType.REGULAR) {
      this.discount = null;
      return;
    }
    if (discount != null && (discount < 0.0 || discount > 0.5)) {
      throw new IllegalArgumentException("Discount must be between 0 and 0.5!");
    }
    this.discount = (discount == null) ? DEFAULT_VIP_DISCOUNT : discount;
  }

  public List<Item> getFavorites() {
    return favorites;
  }

  public Giftable getGift() {
    return gift;
  }

  public void takeGift(Giftable gift) {
    this.gift = gift;
    System.out.println(firstName + " " + lastName + " received a new gift!");
  }

  public void openGift() {
    if (gift != null) {
      gift.openGift();
    } else {
      System.out.println("No gift to open.");
    }
  }

  public void addItemToFavorites(Item item) {
    if (item == null) {
      return;
    }

    String newItemName = item.getName().toLowerCase();
    int newItemId = item.getId();

    for (Item fav : favorites) {
      // If same name or same ID, skip the item
      if (fav.getName().toLowerCase().equals(newItemName) || fav.getId() == newItemId) {
        return;
      }
    }
    favorites.add(item);
  }

  public void removeItemFromFavorites(Item item) {
    if (item == null) {
      return;
    }

    String itemName = item.getName().toLowerCase();

    for (int i = 0; i < favorites.size(); i++) {
      if (favorites.get(i).getName().toLowerCase().equals(itemName)) {
        favorites.remove(i);
        System.out.println(item.getName() + " removed from favorites.");
        return;
      }
    }
    System.out.println(item.getName() + " not found in favorites.");
  }

  @Override
  public String toString() {
    return """
        {
          id: %d,
          firstName: '%s',
          lastName: '%s',
          email: '%s',
          address: %s,
          customerType: '%s',
          discount: %s,
          favorites: %s,
          gift: %s
        }
        """.formatted(id, firstName, lastName, email, address, customerType, discount, favorites, gift);
  }

}
