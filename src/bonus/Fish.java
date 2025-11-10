package bonus;

public class Fish extends Animal implements Pet {
  private String name;

  public Fish() {
    super(0); // fish have no legs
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
  public void walk() {
    System.out.println("The " + getClassName() + " can't walk, he swims instead.");

  }

  @Override
  public void eat() {
    System.out.println("The " + getClassName() + " is eating.");
  }

}
