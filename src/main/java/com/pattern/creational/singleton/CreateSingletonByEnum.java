package com.pattern.creational.singleton;

public class CreateSingletonByEnum {

  public static void main(String[] args) {
    EnumSingleton instance1 = EnumSingleton.INSTANCE;
    System.out.println(instance1.hashCode()); //same hash

    EnumSingleton instance2 = EnumSingleton.INSTANCE;
    System.out.println(instance2.hashCode()); //same hash
  }
}
