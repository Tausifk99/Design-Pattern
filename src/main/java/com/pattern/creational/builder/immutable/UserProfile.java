package com.pattern.creational.builder.immutable;

import java.util.List;

public class UserProfile {

  private final String name;
  private final int age;
  private final List<String> skills;

  private UserProfile(Builder builder) {
    this.name = builder.name;
    this.age = builder.age;
    this.skills = List.copyOf(builder.skills);
  }

  public String getName() {
    return name;
  }

  public int getAge() {
    return age;
  }

  public List<String> getSkills() {
    return skills;
  }

  @Override
  public String toString() {
    return "UserProfile{" +
        "name='" + name + '\'' +
        ", age=" + age +
        ", skills=" + skills +
        '}';
  }

  public static class Builder {

    private String name;
    private int age;
    private List<String> skills;

    public Builder setName(String name) {
      this.name = name;
      return this;
    }

    public Builder setAge(int age) {
      this.age = age;
      return this;
    }

    public Builder setSkills(List<String> skills) {
      this.skills = skills;
      return this;
    }

    public UserProfile build() {
      return new UserProfile(this);
    }
  }
}
