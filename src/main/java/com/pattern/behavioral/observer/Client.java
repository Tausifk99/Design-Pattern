package com.pattern.behavioral.observer;

public class Client {

  /*1. Concept

Definition: Observer Pattern defines a one-to-many dependency between objects so that when one object (Subject) changes its state,
all its dependents (Observers) are notified automatically.

Problem it solves:

Avoids tight coupling between objects.

Useful when multiple parts of a system need to react to a single state change.*/

  public static void main(String[] args) {
    YouTubeChannel channel = new YouTubeChannel();

    Observer sub1 = new Subscriber("Alice");
    Observer sub2 = new Subscriber("Bob");
    Observer sub3 = new Subscriber("Charlie");

    channel.subscribe(sub1);
    channel.subscribe(sub2);
    channel.subscribe(sub3);

    channel.uploadVideo("Observer Pattern in Java");

    channel.unSubscribe(sub2);

    channel.uploadVideo("Strategy Pattern Explained");
  }
}
