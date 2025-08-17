package com.pattern.behavioral.chain_of_responsibility.logger;

public class ConsoleLogger extends Logger {

  public ConsoleLogger(int level) {
    this.level = level;
  }

  @Override
  protected void write(String message) {
    System.out.println("Console Logger : " + message);
  }
}
