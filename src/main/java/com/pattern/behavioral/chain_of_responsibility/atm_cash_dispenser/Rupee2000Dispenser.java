package com.pattern.behavioral.chain_of_responsibility.atm_cash_dispenser;

public class Rupee2000Dispenser extends DispenseChain {

  @Override
  public void dispense(int amount) {
    if (amount >= 2000) {
      int num = amount / 2000;
      int remainder = amount % 2000;
      System.out.println("Dispensing " + num + " X 2000 notes");
      if (remainder != 0) {
        nextDispense.dispense(remainder);
      }
    } else {
      this.nextDispense.dispense(amount);
    }
  }
}
