package com.pattern.behavioral.state;

public class NoCardState implements ATMState {

  @Override
  public void insertCard(ATM atm) {
    System.out.println("Card Inserted.");
    atm.setAtmState(new HasCardState());
  }

  @Override
  public void enterPin(ATM atm) {
    System.out.println("Insert Card Please ...");
  }

  @Override
  public void withdrawCash(ATM atm) {
    System.out.println("Insert Card Please ...");
  }
}
