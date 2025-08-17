package com.pattern.creational.abstract_factory.ui_elements;

public class WindowsButton implements Button {

  @Override
  public void clickButton() {
    System.out.println("Button Clicks Using Windows Button");
  }
}
