package com.pattern.behavioral.state;

public interface ATMState {

  void insertCard(ATM atm);

  void enterPin(ATM atm);

  void withdrawCash(ATM atm);
}
