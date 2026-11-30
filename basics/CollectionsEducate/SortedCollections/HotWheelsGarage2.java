package org.example.Sorteds;

public class HotWheelsGarage2 {
    private String model;
    private int year;
    private String nameCollection;

    public HotWheelsGarage2(String model, int year, String nameCollection) {
        this.model = model;
        this.year = year;
        this.nameCollection = nameCollection;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getNameCollection() {
        return nameCollection;
    }

    public void setNameCollection(String nameCollection) {
        this.nameCollection = nameCollection;
    }
}
