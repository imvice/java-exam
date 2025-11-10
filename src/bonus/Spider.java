package bonus;

public class Spider extends Animal {

  public Spider() {
    super(8); // spiders have 8 legs
  }

  @Override
  public void eat() {
    System.out.println("The " + getClassName() + " is eating.");
  }

}
