package com.pattern.behavioral.command;

public class InsertCommand implements Command {

  private TextDocument textDocument;
  private String text;

  public InsertCommand(TextDocument textDocument, String text) {
    this.textDocument = textDocument;
    this.text = text;
  }

  @Override
  public void execute() {
    textDocument.insertText(text);
  }

  @Override
  public void undo() {
    textDocument.deleteText(text.length());
  }
}
