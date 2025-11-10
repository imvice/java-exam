package bonus;

public class Cat extends Animal implements Pet {
  private String name;

  public Cat() {
    super(4); // cats have 4 legs
  }

  public Cat(String name) {
    this(); // call empty constructor
    this.name = name;
  }

  @Override
  public String getName() {
    return this.name;
  }

  @Override
  public void setName(String name) {
    if (name != null && !name.equals(""))
      this.name = name;
  }

  @Override
  public void play() {
    System.out.println("The " + getClassName() + " is playing.");
  }

  @Override
  public void eat() {
    System.out.println("The " + getClassName() + " is eating.");
  }

}
