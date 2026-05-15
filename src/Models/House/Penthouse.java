package Models.House;

import Models.Users;

public class Penthouse extends house{
    private double TerraceArea;
    private static double LuxuryCoefficient = 1.5;
    private static double TerracePricePerMete = 30;

    public Penthouse(int area, int rooms, int bathrooms,
                     int floors, int home_erea, Users owner, situation situation , double TerraceArea ) {
        super(area, rooms, bathrooms, floors, home_erea, owner, situation);
        super.setBasePrice();
        this.TerraceArea = TerraceArea;
        CalculatePrice();

    }

    @Override
    public void CalculatePrice() {
        setPrice(this.getBaseprice() * LuxuryCoefficient + (TerraceArea * TerracePricePerMete));
    }

    public double getTerraceArea() {
        return TerraceArea;
    }

    @Override
    public String getDetials() {
        return "Owner : " + this.getOwner().getName() +
                "\nArea : " + this.getArea() + "\nBedrooms : " + this.getBedrooms() +
                "\nBathrooms :" + this.getBathrooms() + "\nFloors : " + this.getFloors() +
                "\nHome Area : " + this.getHome_erea()+ "\nAnd the price is :" + this.getPrice()+
                "\nTerrace's Area : " + this.getTerraceArea();


    }
}
