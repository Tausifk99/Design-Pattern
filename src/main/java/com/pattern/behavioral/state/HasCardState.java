package com.pattern.behavioral.state;

public class HasCardState implements ATMState {

  @Override
  public void insertCard(ATM atm) {
    System.out.println("Card Already Inserted.");
  }

  @Override
  public void enterPin(ATM atm) {
    System.out.println("Pin Entered.");
    atm.setAtmState(new AuthenticateState());
  }

  @Override
  public void withdrawCash(ATM atm) {
    System.out.println("Enter Pin First");
  }
}
