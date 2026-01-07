package model;

public class BMIRecord {
    private String name;
    private double height;
    private double weight;
    private double bmi;
    private String category;

    public BMIRecord(String name, double height, double weight, double bmi, String category) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.bmi = bmi;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public double getBmi() {
        return bmi;
    }

    public String getCategory() {
        return category;
    }
}
