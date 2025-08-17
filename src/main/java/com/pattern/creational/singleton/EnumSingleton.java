package com.pattern.creational.singleton;

public enum EnumSingleton {

  INSTANCE;

  /*
  Using Enum we achieve the best practice for creating singleton class
  But it is eager initialization it is use for small object only
  This practice is recommended by Joshua Bloch Author of Effective Java book

  🔥 Why Enum is preferred over Class-based Eager Singleton

Both create instance eagerly.

But Enum adds extra safety:

✅ Serialization safe by default

✅ Reflection safe by default

With class-based eager singleton, you must manually handle serialization and reflection.

That’s why Joshua Bloch said:
👉 “A single-element enum type is the best way to implement a singleton in Java.”
  */
  public void doSomething() {
    System.out.println("Working...");
  }
}
