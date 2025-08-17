package com.pattern.behavioral.command;

public class DeleteCommand implements Command {

  private TextDocument textDocument;
  private String deletedText = "";

  public DeleteCommand(TextDocument textDocument, int length) {
    this.textDocument = textDocument;
    if (length <= textDocument.getContent().length()) {
      this.deletedText = textDocument.getContent().substring(textDocument.getContent().length() - length);
    }
  }

  @Override
  public void execute() {
    textDocument.deleteText(deletedText.length());
  }

  @Override
  public void undo() {
    textDocument.insertText(deletedText);
  }
}
