package com.pattern.creational.builder.immutable;

import java.util.List;

public class Client {

  public static void main(String[] args) {
    UserProfile.Builder builder = new UserProfile.Builder();
    builder.setName("Tausif");
    builder.setAge(26);
    UserProfile userProfile = builder.setSkills(List.of("hello")).build();
    System.out.println(userProfile);
/*    List<String> skills = userProfile.getSkills();
    skills.add("new Skill"); //cannot modify*/

  }

}
