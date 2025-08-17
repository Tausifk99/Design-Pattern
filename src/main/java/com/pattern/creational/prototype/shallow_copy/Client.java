package com.pattern.creational.prototype.shallow_copy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Client {

  /*Prototype pattern is a creational pattern where instead of creating new objects from
   scratch (using new), you clone an existing object (a prototype).
   This is useful when object creation is costly (CPU/memory) or when you need similar objects with slight variations.
   */

  public static void main(String[] args) {
    List<String> pages = new ArrayList<>();
    pages.add("page1");
    Document document = new Document("Hello World", pages);
    document.show();

    Document cloned = document.clone();
    cloned.addPage("page2");
    cloned.show();
  }

}
