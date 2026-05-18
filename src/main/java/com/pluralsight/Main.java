package com.pluralsight;


import com.pluralsight.finance.Gold;
import com.pluralsight.finance.House;
import com.pluralsight.finance.Jewelry;
import com.pluralsight.finance.Portfolio;


public class Main {
    public static void main(String[] args) {
        Portfolio portfolio = new Portfolio("Main portfolio", "Janice Escobar");
        portfolio.add(new Jewelry("earrings", 200, 4));
        portfolio.add(new Gold("Gold necklace", 200, 3));
        portfolio.add(new House("Vacation House", 300000, 2000, 500, 7));
        System.out.println(portfolio.getLeastValuable());
    }
}
