import java.time.LocalDate;
import java.util.List;

public class VipOrder extends Order {
  public VipOrder(String name, Address deliveryAddress, List<Item> itemsInOrder, Customer customer,
      PaymentType paymentType, LocalDate orderDate) {
    super(name, deliveryAddress, itemsInOrder, customer, paymentType, orderDate);
  }

  @Override
  protected int calculateTotalPrice() {
    if (getCustomer().getCustomerType() != CustomerType.VIP) {
      throw new IllegalArgumentException("Regular customers cannot create VIP orders!");
    }

    int sum = 0;
    for (Item item : getItemsInOrder()) {
      sum += item.getPrice();
    }
    double discount = getCustomer().getDiscount();

    return (int) (sum * (1 - discount));
  }

}
