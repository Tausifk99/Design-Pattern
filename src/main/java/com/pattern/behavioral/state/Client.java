package com.pattern.behavioral.state;

public class Client {

  public static void main(String[] args) {
    ATM atm = new ATM();

    atm.withdrawCash(atm);
    atm.insertCard(atm);
    atm.enterPin(atm);
    atm.withdrawCash(atm);
  }

}
