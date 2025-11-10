public class Item {
  private static int counter = 1;
  private final int id;
  private String name;
  private int price;

  public Item(String name, int price) {
    this.id = counter++;
    this.name = name;
    this.price = price;
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getPrice() {
    return price;
  }

  public void setPrice(int price) {
    this.price = price;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof Item)) {
      return false;
    }
    Item other = (Item) o;
    return id == other.id;
  }

  @Override
  public int hashCode() {
    return Integer.hashCode(id);
  }

  @Override
  public String toString() {
    return "{ id: " + id +
        ", name: '" + name + "'" +
        ", price: " + price + " }";
  }

}
