package com.pattern.behavioral.chain_of_responsibility.atm_cash_dispenser;

public class Rupee500Dispenser extends DispenseChain {

  @Override
  public void dispense(int amount) {
    if (amount >= 500) {
      int num = amount / 500;
      int remainder = amount % 500;
      System.out.println("Dispensing " + num + " X 500 notes");
      if (remainder != 0) {
        nextDispense.dispense(remainder);
      }
    } else {
      nextDispense.dispense(amount);
    }
  }
}
