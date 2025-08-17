package com.pattern.creational.factory;

public class MargaritaPizza implements Pizza {

  @Override
  public void prepare() {
    System.out.println("Preparing Margarita Pizza ....");
  }
}
