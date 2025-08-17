package com.pattern.creational.abstract_factory.furniture;

public class VictorianFurnitureFactory implements FurnitureFactory {

  @Override
  public Chair createChair() {
    return new VictorianChair();
  }

  @Override
  public Sofa createSofa() {
    return new VictorianSofa();
  }
}
