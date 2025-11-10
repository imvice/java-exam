package bonus;

public abstract class Animal {
  private final int legs;

  public Animal(int legs) {
    this.legs = legs;
  }

  public String getClassName() {
    return this.getClass().getSimpleName();
  }

  public void walk() {
    System.out.println("The " + getClassName() + " walks on " + legs + " legs.");
  }

  public abstract void eat();
  
}
