package com.pattern.creational.abstract_factory.ui_elements;

public class WindowsUIElementFactory implements UIFactory {

  @Override
  public Button createButton() {
    return new WindowsButton();
  }

  @Override
  public CheckBox createCheckBox() {
    return new WindowsCheckBox();
  }
}
