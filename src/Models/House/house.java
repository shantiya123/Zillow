package Models.House;

import Models.Users;
import Models.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public abstract class house extends models {
    public static Map<Integer , Double> erea_coefficient = new HashMap<>();
    private static final long serialVersionUID = 1L;
    public static int Basepricepermetter = 100;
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
    private boolean IsImmediateSale = false;

    public house(int area, int rooms, int bathrooms, int floors, int home_erea, Users owner, situation situation) {
        Area = area;
        this.bedrooms = rooms;
        this.bathrooms = bathrooms;
        this.floors = floors;
        this.home_erea = home_erea;
        this.owner = owner;
        this.situation = situation;
        setID();
        setDbfile("House");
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

    public void setTenant(Users tenant) {
        this.tenant = tenant;
    }

    public boolean isImmediateSale() {
        return IsImmediateSale;
    }

    public void setImmediateSale() {
        IsImmediateSale = true;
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
        return Math.round(price * 1000.0)/1000.0;
    }


    public Users getTenant() {
        return tenant;
    }

    public abstract void CalculatePrice();

    @Override
    public void save() {
        ArrayList<house> houses = loadAll(getDbfile());
        houses.add(this);
        saveAll(houses , getDbfile());
    }

    @Override
    public void delete() {
        ArrayList<house> houses = loadAll(getDbfile());
        house deleteItem = null;
        for (house i: houses){
            if (i.getID().equals(this.getID())){
                deleteItem = i;
            }
        }
        houses.remove(deleteItem);
        saveAll(houses, getDbfile());
    }

    @Override
    public void update() {
        this.delete();
        this.save();
    }

    public int getArea() {
        return Area;
    }

    public int getBathrooms() {
        return bathrooms;
    }

    public int getHome_erea() {
        return home_erea;
    }

    public void setOwner(Users owner) {
        this.owner = owner;
    }


    public abstract String getDetials();

    public void immediateSale(){
        Users real_estate = Users.getReal_estate();
        Users costumer = Users.getCurrentUser();
        price = this.getPrice() * 0.9;
        this.setOwner(real_estate);
        this.setSituation(Models.House.situation.Both_sale_and_rent);
        costumer.increaseBalance(price);
    }

    public String getSimpleDetails(){
        String type = " ";
        if (this instanceof Apartment)
            type = "Apartment";
        else if (this instanceof Penthouse)
            type = "Penthouse";
        else if (this instanceof Villa)
            type = "Villa";
        return type + " " + this.getArea() +" metters from " + this.getOwner().getName() +
                " in " + this.getHome_erea()+ " area " + "ID :" + this.getID();
    }

}

