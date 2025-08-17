package com.pattern.behavioral.template_method;

public class Client {

  public static void main(String[] args) {
    PaymentProcessor paymentProcessor1 = new CreditCardPayment();

    paymentProcessor1.processPayment();

    PaymentProcessor paymentProcessor2 = new PaypalPayment();

    paymentProcessor2.processPayment();
  }
}
