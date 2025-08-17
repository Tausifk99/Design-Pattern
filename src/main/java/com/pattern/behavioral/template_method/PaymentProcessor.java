package com.pattern.behavioral.template_method;

public abstract class PaymentProcessor {

  public final void processPayment() {
    authenticate();
    validatePaymentDetails();
    makePayment();
    sendReceipt();
  }

  private void authenticate() {
    System.out.println("Authenticating User ...");
  }

  protected abstract void validatePaymentDetails();

  protected abstract void makePayment();

  private void sendReceipt() {
    System.out.println("Send Receipt to User");
  }


}
