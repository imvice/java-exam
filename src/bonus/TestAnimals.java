package bonus;

public class TestAnimals {
  public static void main(String[] args) {
    Animal spider = new Spider();
    Animal cat = new Cat("Fluffy");
    Animal fish = new Fish();

    spider.walk();
    spider.eat();

    cat.walk();
    cat.eat();
    
    fish.walk();
    fish.eat();

    System.out.println("\n---Cat from Cat Class---");
    Cat cat2 = new Cat("Mitzi");
    cat2.walk();
    cat2.play();
    cat2.eat();

    System.out.println("\n---Fish from Fish Class---");
    Fish fish2 = new Fish();
    fish2.walk();
    fish2.eat();
    fish2.play();
  }
}
