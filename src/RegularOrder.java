import java.time.LocalDate;
import java.util.List;

public class RegularOrder extends Order {

  public RegularOrder(String name, Address deliveryAddress, List<Item> itemsInOrder, Customer customer,
      PaymentType paymentType, LocalDate orderDate) {
    super(name, deliveryAddress, itemsInOrder, customer, paymentType, orderDate);
  }

  @Override
  protected int calculateTotalPrice() {
    int sum = 0;
    for (Item item : getItemsInOrder()) {
      sum += item.getPrice();
    }
    // no discount for regulars
    return sum;
  }
}
