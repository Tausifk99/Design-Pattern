package com.pattern.creational.singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class BreakSingletonByReflection {

  public static void main(String[] args) {
    BillPughSingleton instance1 = BillPughSingleton.getInstance();
    System.out.println(instance1.hashCode());  //same hash

    BillPughSingleton instance2 = BillPughSingleton.getInstance();
    System.out.println(instance2.hashCode()); //same hash

    //Now Reflection API to Break singleton
    try {
      Constructor<BillPughSingleton> constructor = BillPughSingleton.class.getDeclaredConstructor();
      constructor.setAccessible(true);
      BillPughSingleton billPughSingleton = constructor.newInstance();
      System.out.println(billPughSingleton.hashCode()); // Different Hash
    } catch (InvocationTargetException | InstantiationException | IllegalAccessException | NoSuchMethodException e) {
      System.out.println("Reflection Fail with error : " + e);
    }
  }
}
