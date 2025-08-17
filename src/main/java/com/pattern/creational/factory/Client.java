package com.pattern.creational.factory;

public class Client {

  /*
  ✅ Advantages

Encapsulates object creation.

Reduces coupling between client and concrete classes.

Supports Open/Closed Principle (add new types without modifying client code).

❌ Disadvantages

Can introduce many factory classes → complexity.

If misused, code becomes harder to follow.
  */

  public static void main(String[] args) {
    Pizza veggie = PizzaFactory.getPizza("veggie");
    veggie.prepare();

    Pizza margarita = PizzaFactory.getPizza("margarita");
    margarita.prepare();
  }
}
