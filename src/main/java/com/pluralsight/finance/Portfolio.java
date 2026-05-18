package com.pluralsight.finance;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    private String name;
    private String owner;
    private List<Valuable> assets;

    public Portfolio(String name, String owner){
        this.name = name;
        this.owner = owner;
        assets = new ArrayList<>();

    }

    public void add(Valuable asset){
        assets.add(asset);
    }
    public double getValue(){
        double total = 0;
        for (Valuable asset: assets){
            total += asset.getValue();
        }
        return total;

//        double[] total = {0};
//        assets.forEach(asset-> {
//            total[0] += asset.getValue();
//        });
//        return total[0];
    }
    public Valuable getMostValuable(){
       Collections.sort(assets);
       return assets.getLast();
    }
    public Valuable getLeastValuable(){
        Collections.sort(assets);
        return assets.getFirst();
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public List<Valuable> getAssets() {
        return assets;
    }

    public void setAssets(List<Valuable> assets) {
        this.assets = assets;
    }
}
