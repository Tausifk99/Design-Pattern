package com.pattern.creational.abstract_factory.ui_elements;

public class MacUIElementFactory implements UIFactory {

  @Override
  public Button createButton() {
    return new MacButton();
  }

  @Override
  public CheckBox createCheckBox() {
    return new MacCheckBox();
  }
}
