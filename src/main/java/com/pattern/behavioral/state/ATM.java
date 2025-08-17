package com.pattern.behavioral.state;

public class ATM implements ATMState {

  private ATMState atmState;

  public void setAtmState(ATMState atmState) {
    this.atmState = atmState;
  }

  public ATM() {
    this.atmState = new NoCardState();
  }


  @Override
  public void insertCard(ATM atm) {
    atmState.insertCard(atm);
  }

  @Override
  public void enterPin(ATM atm) {
    atmState.enterPin(atm);
  }

  @Override
  public void withdrawCash(ATM atm) {
    atmState.withdrawCash(atm);
  }
}
