package com.pattern.creational.singleton;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class BreakSingletonBySerialization {

  public static void main(String[] args) {
    BillPughSingleton instance1 = BillPughSingleton.getInstance();
    System.out.println(instance1.hashCode());  //same hash

    BillPughSingleton instance2 = BillPughSingleton.getInstance();
    System.out.println(instance2.hashCode()); //same hash

    //Now Break Singleton With Serialization and Deserialization

    try {
      //Serialize
      ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("obj.ser"));
      objectOutputStream.writeObject(instance1);

      //Deserialize
      ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("obj.ser"));
      BillPughSingleton deserializedObject = (BillPughSingleton) objectInputStream.readObject();
      System.out.println(deserializedObject.hashCode());
    } catch (Exception e) {
      System.out.println("Fail to serialize or deserialize with error : " + e);
    }

  }
}
