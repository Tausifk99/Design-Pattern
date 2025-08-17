package com.pattern.creational.abstract_factory.furniture;

public class Client {

  public static void main(String[] args) {
    FurnitureFactory modernFurnitureFactory = new ModernFurnitureFactory();
    Chair modernChair = modernFurnitureFactory.createChair();
    Sofa modernSofa = modernFurnitureFactory.createSofa();

    modernChair.sitOn();
    modernSofa.relaxOn();

    VictorianFurnitureFactory victorianFurnitureFactory = new VictorianFurnitureFactory();
    Chair victorianChair = victorianFurnitureFactory.createChair();
    Sofa victorianSofa = victorianFurnitureFactory.createSofa();

    victorianChair.sitOn();
    victorianSofa.relaxOn();

  }
}
