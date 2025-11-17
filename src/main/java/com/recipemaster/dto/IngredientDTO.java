package com.recipemaster.dto;

public class IngredientDTO {
    private Long id;
    private String name;
    private String amount;

    public IngredientDTO() {}

    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }
}