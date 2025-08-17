package com.pattern.behavioral.chain_of_responsibility.atm_cash_dispenser;

public class Rupee100Dispenser extends DispenseChain {

  @Override
  public void dispense(int amount) {
    if (amount >= 100) {
      int num = amount / 100;
      int remainder = amount % 100;
      System.out.println("Dispensing " + num + " X 100 notes");
      if (remainder != 0) {
        System.out.println("Cannot dispense remaining amount: " + remainder);
      }
    } else {
      System.out.println("Amount should be multiples of 100.");
    }
  }
}
