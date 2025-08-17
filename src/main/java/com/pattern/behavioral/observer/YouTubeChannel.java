package com.pattern.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel implements Subject {

  private List<Observer> observers = new ArrayList<>();

  @Override
  public void subscribe(Observer observer) {
    observers.add(observer);
  }

  @Override
  public void unSubscribe(Observer observer) {
    observers.remove(observer);
  }

  @Override
  public void notifyObservers(String message) {
    for (Observer observer : observers) {
      observer.update(message);
    }
  }

  public void uploadVideo(String title) {
    System.out.println("Channel Uploaded : " + title);
    notifyObservers("New Video :" + title);
  }
}
