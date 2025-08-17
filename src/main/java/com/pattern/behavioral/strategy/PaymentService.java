package com.pattern.behavioral.strategy;

public class PaymentService {

  private PaymentStrategy paymentStrategy;

  public PaymentService(PaymentStrategy paymentStrategy) {
    this.paymentStrategy = paymentStrategy;
  }

  public void payBill(int amount) {
    paymentStrategy.pay(amount);
  }
}
