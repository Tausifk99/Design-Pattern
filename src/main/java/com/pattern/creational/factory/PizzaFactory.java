package com.pattern.creational.factory;

public class PizzaFactory {

  public static Pizza getPizza(String pizzaName) {
    if (pizzaName.equalsIgnoreCase("veggie")) {
      return new VeggiePizza();
    } else if (pizzaName.equalsIgnoreCase("margarita")) {
      return new MargaritaPizza();
    } else {
      throw new RuntimeException("Unknown Pizza");
    }
  }

}
