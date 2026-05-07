package Models.House;

import Models.Users;
import Models.models;

import java.util.HashMap;
import java.util.Map;

public abstract class house extends models {
    public static Map<Integer , Double> erea_coefficient = new HashMap<>();

    public static int Basepricepermetter = 100_000_000;
    private int Area ;
    private int bedrooms;
    private int bathrooms;
    private int floors;
    private int home_erea;
    private Users owner;
    private Users tenant = null;
    private situation situation;
    private double baseprice;
    private double price;
    private double mounthlyrent ;

    public house(int area, int rooms, int bathrooms, int floors, int home_erea, Users owner, situation situation) {
        Area = area;
        this.bedrooms = rooms;
        this.bathrooms = bathrooms;
        this.floors = floors;
        this.home_erea = home_erea;
        this.owner = owner;
        this.situation = situation;

    }

    {
        erea_coefficient.put(1 , 1.8);
        erea_coefficient.put(2 , 1.4);
        erea_coefficient.put(3 , 1.1);
        erea_coefficient.put(4 , 0.8);

    }
    public void setBasePrice() {
        this.baseprice = this.Area * Basepricepermetter * erea_coefficient.get(this.home_erea);
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setSituation(situation situation) {
        this.situation = situation;
    }

    public situation getSituation() {
        return situation;
    }

    public double getMounthlyrent() {
        return mounthlyrent = this.price * 0.004;
    }

    public double getBaseprice() {
        return baseprice;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public Users getOwner() {
        return owner;
    }

    public int getFloors() {
        return floors;
    }

    public double getPrice() {
        return price;
    }

    public Users getTenant() {
        return tenant;
    }

    public abstract void CalculatePrice();

    @Override
    public void save() {

    }
    /*@Override
    public <T extends models> T get(String data) {
        return null;
    }*/
}
