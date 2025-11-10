import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Order {
  private static int counter = 1;
  private final int id;
  private final String name;
  private final List<Item> itemsInOrder;
  private final Customer customer;
  private final LocalDate orderDate;
  private Address deliveryAddress;
  private PaymentType paymentType;
  private int total;

  @SuppressWarnings("OverridableMethodCallInConstructor")
  public Order(String name, Address deliveryAddress, List<Item> itemsInOrder, Customer customer,
      PaymentType paymentType, LocalDate orderDate) {
    this.id = counter++;
    this.name = name;
    this.deliveryAddress = deliveryAddress;
    if (itemsInOrder == null) {
      this.itemsInOrder = new ArrayList<>();
    } else {
      this.itemsInOrder = itemsInOrder;
    }
    this.customer = customer;
    this.paymentType = paymentType;
    this.orderDate = orderDate;
    this.total = calculateTotalPrice();
    if (customer != null) {
      for (Item item : this.itemsInOrder) {
        customer.addItemToFavorites(item);
      }
    }
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public Address getDeliveryAddress() {
    return deliveryAddress;
  }

  public void setDeliveryAddress(Address deliveryAddress) {
    this.deliveryAddress = deliveryAddress;
  }

  public List<Item> getItemsInOrder() {
    return itemsInOrder;
  }

  public Customer getCustomer() {
    return customer;
  }

  public PaymentType getPaymentType() {
    return paymentType;
  }

  public void setPaymentType(PaymentType paymentType) {
    this.paymentType = paymentType;
  }

  public LocalDate getOrderDate() {
    return orderDate;
  }

  public int getTotal() {
    return total;
  }

  public void addItemToOrder(Item item) {
    if (!itemsInOrder.contains(item)) {
      itemsInOrder.add(item);
      total = calculateTotalPrice();
    }
  }

  public void removeItemFromOrder(Item item) {
    if (itemsInOrder.contains(item)) {
      itemsInOrder.remove(item);
      total = calculateTotalPrice();
    } else {
      System.out.println("Item not found in order.");
    }
  }

  @Override
  public String toString() {
    return """
        {
          id: %d,
          name: '%s',
          deliveryAddress: %s,
          itemsInOrder: %s,
          customer: %s,
          paymentType: '%s',
          orderDate: '%s',
          total: %d
        }
        """.formatted(id, name, deliveryAddress, itemsInOrder, customer, paymentType, orderDate, total);
  }

  protected abstract int calculateTotalPrice();
}
