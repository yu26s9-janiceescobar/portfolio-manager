package com.pluralsight.finance;

public class House extends FixedAsset {
    private int yearBuilt;
    private int squareFoot;
    private int bedrooms;
    public House(String name, double marketValue, int yearBuilt, int squareFoot, int bedrooms){
        super(name, marketValue);
        this.yearBuilt = yearBuilt;
        this.squareFoot = squareFoot;
        this.bedrooms = bedrooms;
    }

    @Override
    public double getValue(){
        return getMarketValue();
    }

    public int getYearBuilt() {
        return yearBuilt;
    }

    public void setYearBuilt(int yearBuilt) {
        this.yearBuilt = yearBuilt;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }
}
