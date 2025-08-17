package com.pattern.behavioral.chain_of_responsibility.atm_cash_dispenser;

public class Client {

  public static void main(String[] args) {
    ATM atm = new ATM();
    atm.withdraw(100);
  }
}
