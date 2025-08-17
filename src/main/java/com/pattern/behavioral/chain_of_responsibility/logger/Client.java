package com.pattern.behavioral.chain_of_responsibility.logger;

public class Client {

  private static Logger getChainsOfLogger() {
    Logger consoleLogger = new ConsoleLogger(Logger.INFO);
    Logger fileLogger = new FileLogger(Logger.DEBUG);
    Logger errorLogger = new ErrorLogger(Logger.ERROR);

    fileLogger.setNextLogger(consoleLogger);
    errorLogger.setNextLogger(fileLogger);

    return errorLogger;
  }

  public static void main(String[] args) {
    Logger loggerChain = getChainsOfLogger();

    loggerChain.logMessage(Logger.INFO, "This is an info message");
    loggerChain.logMessage(Logger.DEBUG, "This is an debug message");
    loggerChain.logMessage(Logger.ERROR, "This is an error message");
  }
}
