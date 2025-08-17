package com.pattern.creational.singleton;

public class SyncLazySingleton {

  private static SyncLazySingleton instance;

  private SyncLazySingleton() {

  }

  public synchronized static SyncLazySingleton getInstance() {
    if (instance == null) {
      return new SyncLazySingleton();
    }
    return instance;
  }
}
