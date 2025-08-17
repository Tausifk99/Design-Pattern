package com.pattern.creational.abstract_factory.furniture;

public class ModernFurnitureFactory implements FurnitureFactory {

  @Override
  public Chair createChair() {
    return new ModernChair();
  }

  @Override
  public Sofa createSofa() {
    return new ModernSofa();
  }
}
