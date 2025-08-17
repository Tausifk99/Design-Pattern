package com.pattern.creational.singleton;

public class DLCSingleton {

  /*
  🔹 Instruction Reordering Problem

The JVM and CPU may reorder steps for optimization.
So it can happen in this order:

Allocate memory.

Assign reference to instance.

Initialize the object.

👉 Now, if Thread A is creating the singleton and Thread B calls getInstance() at the same time:

Thread B might see instance != null (step 2 already done).

But the object is not yet fully constructed (step 3 not done).

Thread B could get a half-initialized object → very dangerous bug.

🔹 Role of volatile

Declaring:

private static volatile DCLSingleton instance;


does two things:

Visibility guarantee → once Thread A sets instance, all threads immediately see the updated value.

Prevents instruction reordering → ensures that object initialization (step 3) is completed before the reference is assigned (step 2).

This means another thread will never observe a partially constructed object.
  */

  private volatile static DLCSingleton instance;

  private DLCSingleton() {

  }

  public static DLCSingleton getInstance() {
    if (instance == null) {
      synchronized (DLCSingleton.class) {
        if (instance == null) {
          return new DLCSingleton();
        }
      }
    }
    return instance;
  }
}
