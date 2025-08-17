package com.pattern.creational.builder.mutable;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

  private String customerName;
  private List<String> items;

  public ShoppingCart(Builder builder) {
    this.customerName = builder.customerName;
    this.items = new ArrayList<>(builder.items);
  }

  public String getCustomerName() {
    return customerName;
  }

  public List<String> getItems() {
    return items;
  }

  @Override
  public String toString() {
    return "ShoppingCart{" +
        "customerName='" + customerName + '\'' +
        ", items=" + items +
        '}';
  }

  public static class Builder {

    private String customerName;
    private List<String> items;

    public Builder setCustomerName(String customerName) {
      this.customerName = customerName;
      return this;
    }

    public Builder setItems(List<String> items) {
      this.items = items;
      return this;
    }

    public ShoppingCart build() {
      return new ShoppingCart(this);
    }
  }

}
