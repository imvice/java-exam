public class Address {
  private String country, city, street;
  private int houseNumber;

  public Address(String country, String city, String street, int houseNumber) {
    this.country = country;
    this.city = city;
    this.street = street;
    this.houseNumber = houseNumber;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  public String getCity() {
    return city;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public String getStreet() {
    return street;
  }

  public void setStreet(String street) {
    this.street = street;
  }

  public int getHouseNumber() {
    return houseNumber;
  }

  public void setHouseNumber(int houseNumber) {
    this.houseNumber = houseNumber;
  }

  @Override
  public String toString() {
    return "{ country: '" + country + "'" +
        ", city: '" + city + "'" +
        ", street: '" + street + "'" +
        ", houseNumber: " + houseNumber + " }";
  }

}
