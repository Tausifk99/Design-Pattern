package com.pattern.behavioral.command;

public class TextDocument {

  private StringBuilder content = new StringBuilder();


  public void insertText(String text) {
    content.append(text);
  }

  public void deleteText(int length) {
    if (length <= content.length()) {
      content.delete(content.length() - length, content.length());
    }
  }

  public String getContent() {
    return content.toString();
  }
}
