package com.pattern.behavioral.chain_of_responsibility.logger;

public class FileLogger extends Logger {

  public FileLogger(int level) {
    this.level = level;
  }

  @Override
  protected void write(String message) {
    System.out.println("File Logger : " + message);
  }
}
