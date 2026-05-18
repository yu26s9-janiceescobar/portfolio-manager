package com.pluralsight.finance;

public abstract class FixedAsset implements Valuable{
    private String name;
    private double marketValue;

    public FixedAsset(String name, double marketValue){
        this.name = name;
        this.marketValue = marketValue;
    }

    public int compareTo(Valuable other){
        return Double.compare(this.getValue(), other.getValue());
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public double getMarketValue(){
        return marketValue;
    }
}
