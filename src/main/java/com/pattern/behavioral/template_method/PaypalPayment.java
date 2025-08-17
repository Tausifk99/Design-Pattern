package com.pattern.behavioral.template_method;

public class PaypalPayment extends PaymentProcessor {

  @Override
  protected void validatePaymentDetails() {
    System.out.println("Validating Paypal Payment Details");
  }

  @Override
  protected void makePayment() {
    System.out.println("Make Payment Using Paypal");
  }
}
