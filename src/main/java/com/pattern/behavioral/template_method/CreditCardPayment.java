package com.pattern.behavioral.template_method;

public class CreditCardPayment extends PaymentProcessor {

  @Override
  protected void validatePaymentDetails() {
    System.out.println("Validating CreditCard Payment Details");
  }

  @Override
  protected void makePayment() {
    System.out.println("Make Payment Using CreditCard");
  }
}
