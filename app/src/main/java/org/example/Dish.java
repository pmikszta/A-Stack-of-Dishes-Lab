package org.example;

public class Dish {
    public String description;

    public Dish(String description) {
        this.description = description;
    }
  // added since it does a weird thing where it shows a guid for the object rather than the description
    @Override
    public String toString() {
        return "Dish: " + description;
    }
}
