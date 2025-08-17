package com.pattern.creational.prototype.shallow_copy;

import java.util.ArrayList;
import java.util.List;

public class Document implements Prototype {

  private String title;
  private List<String> pages;

  public Document(String title, List<String> pages) {
    this.title = title;
    this.pages = pages;
  }

  public void addPage(String page) {
    pages.add(page);
  }

  public void show() {
    System.out.println("Title: " + title);
    System.out.println("Pages: " + pages);
  }

  @Override
  public Document clone() {
    return new Document(this.title, this.pages);
  }
}
