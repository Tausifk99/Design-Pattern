package com.pattern.creational.builder.mutable;

import com.pattern.creational.builder.mutable.ShoppingCart.Builder;
import java.util.Arrays;

public class Client {

  public static void main(String[] args) {
    ShoppingCart shoppingCart = new Builder()
        .setCustomerName("Tausif")
        .setItems(Arrays.asList("burger", "pizza"))
        .build();

    System.out.println(shoppingCart);
  }
}
