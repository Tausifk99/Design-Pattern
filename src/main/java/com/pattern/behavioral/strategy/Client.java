package com.pattern.behavioral.strategy;

public class Client {

  /*1. Concept

Definition: The Strategy Pattern allows you to define a family of algorithms (strategies), put each in a separate class, and make them interchangeable at runtime.

Problem it solves:

If you have many if-else or switch-case statements for different behaviors.

When behavior changes often depending on user choice, configuration, or runtime conditions.

👉 Instead of hardcoding all behaviors, you encapsulate them in separate classes.
*/

  public static void main(String[] args) {
    PaymentService paymentService1 = new PaymentService(new CreditCardPayment());
    paymentService1.payBill(500);

    PaymentService paymentService2 = new PaymentService(new PaypalPayment());
    paymentService2.payBill(600);
  }

}
