package com.pattern.creational.singleton;

import java.io.Serial;
import java.io.Serializable;

public class BillPughSingleton implements Serializable {

  /*
  Uses classloader guarantees and is lazy + thread-safe without synchronization overhead.
  This is recommended Approach for lazy singleton class
  But still there is two issue
  1-Reflection API can break it
  2-Serialization and Deserialization can change the object
  */

  private BillPughSingleton() {
    //Add extra Defend check to avoid Reflection Access
    if (Holder.INSTANCE != null) {
      throw new RuntimeException("Use getInstance(), not reflection!");
    }
  }

  private static class Holder {

    private static final BillPughSingleton INSTANCE = new BillPughSingleton();
  }

  public static BillPughSingleton getInstance() {
    return Holder.INSTANCE;
  }

  @Serial
  protected Object readResolve() {
    return getInstance();
  }
}
