package com.pattern.creational.abstract_factory.ui_elements;

public class Client {

  /*
  Abstract Factory Pattern
📝 Concept

Provides an interface for creating families of related objects without specifying their concrete classes.

While Factory Method creates one product, Abstract Factory creates multiple related products.

👉 Think of it as:

Factory Method = one factory → one product type.

Abstract Factory = one factory → a whole family of related products.

Factory vs Abstract Factory

Factory Method: Creates one type of product.

Abstract Factory: Creates a set of related products.

👉 Example:

Factory Method: PizzaFactory.getPizza("Margherita").

Abstract Factory: FurnitureFactory gives you Chair + Sofa + Table, all in the same style (Modern/Victorian).
  */

  public static void main(String[] args) {
    UIFactory windowsUIElementFactory = new WindowsUIElementFactory();
    Button windowsButton = windowsUIElementFactory.createButton();
    CheckBox windowsCheckBox = windowsUIElementFactory.createCheckBox();

    windowsButton.clickButton();
    windowsCheckBox.tickCheckBox();

    UIFactory macUIElementFactory = new MacUIElementFactory();
    Button macButton = macUIElementFactory.createButton();
    CheckBox macCheckBox = macUIElementFactory.createCheckBox();

    macButton.clickButton();
    macCheckBox.tickCheckBox();
  }
}
