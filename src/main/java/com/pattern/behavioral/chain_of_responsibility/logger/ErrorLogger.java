package com.pattern.behavioral.chain_of_responsibility.logger;

public class ErrorLogger extends Logger {

  public ErrorLogger(int level) {
    this.level = level;
  }

  @Override
  protected void write(String message) {
    System.out.println("Error Logger : " + message);
  }
}
