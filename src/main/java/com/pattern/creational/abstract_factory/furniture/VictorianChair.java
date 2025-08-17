package com.pattern.creational.abstract_factory.furniture;

public class VictorianChair implements Chair {

  @Override
  public void sitOn() {
    System.out.println("Sitting On Victorian Chair");
  }
}
