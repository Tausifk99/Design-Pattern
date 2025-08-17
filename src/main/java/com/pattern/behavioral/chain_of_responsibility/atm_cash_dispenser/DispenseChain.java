package com.pattern.behavioral.chain_of_responsibility.atm_cash_dispenser;

public abstract class DispenseChain {

  protected DispenseChain nextDispense;

  public void setNextDispense(DispenseChain nextDispense) {
    this.nextDispense = nextDispense;
  }

  public abstract void dispense(int amount);
}
