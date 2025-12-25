package com.example.toys.model;

/**
 * Toy POJO (Bean).
 * @author ENTELENS - Noor Alam Shaikh
 */
public class Toy {

    private Long id;
    private String name;
    private String category;
    private int ageGroup;
    private double price;

    public Toy() {}

    public Toy(Long id, String name, String category, int ageGroup, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.ageGroup = ageGroup;
        this.price = price;
    }

    //newly created
    public Toy(long id, String name) {
		this.id = id;
		this.name = name;
	}

	public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getAgeGroup() { return ageGroup; }
    public void setAgeGroup(int ageGroup) { this.ageGroup = ageGroup; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
