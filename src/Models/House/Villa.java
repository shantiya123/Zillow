package Models.House;

import Models.Users;

public class Villa extends house{
    private static double YardPricePerMeter = 40;
    private static int FloorPremium = 60;
    private int YardArea;


    public Villa(int area, int rooms, int bathrooms, int floors,
                 int home_erea, Users owner, situation situation ,int YardArea ) {
        super(area, rooms, bathrooms, floors, home_erea, owner, situation);
        this.YardArea = YardArea;
        super.setBasePrice();
        CalculatePrice();
    }

    @Override
    public void CalculatePrice() {
        setPrice(getBaseprice() + YardArea * YardPricePerMeter + getFloors() * FloorPremium);
    }

    public int getYardArea() {
        return YardArea;
    }

    @Override
    public String getDetials() {
        return "Owner : " + this.getOwner().getName() +
                "\nArea : " + this.getArea() + "\nBedrooms : " + this.getBedrooms() +
                "\nBathrooms :" + this.getBathrooms() + "\nFloors : " + this.getFloors() +
                "\nHome Area : " + this.getHome_erea() + "\nYard's area : " + this.YardArea
                + "\nAnd the price is :" + this.getPrice();
    }
}
