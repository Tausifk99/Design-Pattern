package com.pattern.creational.abstract_factory.ui_elements;

public class MacButton implements Button {

  @Override
  public void clickButton() {
    System.out.println("Button Clicks Using Mac Button");
  }
}
