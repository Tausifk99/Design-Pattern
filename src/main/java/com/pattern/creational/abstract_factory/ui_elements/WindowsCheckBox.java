package com.pattern.creational.abstract_factory.ui_elements;

public class WindowsCheckBox implements CheckBox {

  @Override
  public void tickCheckBox() {
    System.out.println("CheckBox Tick Using Windows CheckBox");
  }
}
