package com.pattern.behavioral.chain_of_responsibility.atm_cash_dispenser;

public class ATM {

  private DispenseChain dispenseChain;

  public ATM() {
    this.dispenseChain = new Rupee2000Dispenser();
    DispenseChain rupee500Dispenser = new Rupee500Dispenser();
    DispenseChain rupee100Dispenser = new Rupee100Dispenser();

    dispenseChain.setNextDispense(rupee500Dispenser);
    rupee500Dispenser.setNextDispense(rupee100Dispenser);
  }

  public void withdraw(int amount) {
    if (amount % 100 != 0) {
      System.out.println("Amount should be multiples of 100.");
      return;
    }
    dispenseChain.dispense(amount);
  }
}
