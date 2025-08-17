package com.pattern.behavioral.state;

public class AuthenticateState implements ATMState {

  @Override
  public void insertCard(ATM atm) {
    System.out.println("Card Already Inserted.");
  }

  @Override
  public void enterPin(ATM atm) {
    System.out.println("Pin Entered");
  }

  @Override
  public void withdrawCash(ATM atm) {
    System.out.println("Cash Dispensed");
  }
}
