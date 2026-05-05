package Models.House;

import Models.Users;

public class Villa extends house{
    private static double YardPricePerMeter = 40;
    private static int FloorPremium = 60;
    private int YardArea;


    public Villa(int area, int rooms, int bathrooms, int floors,
                 int home_erea, Users owner, situation situation ,int YardArea ,double YardPricePerMeter ) {
        super(area, rooms, bathrooms, floors, home_erea, owner, situation);
        this.YardArea = YardArea;
    }

    @Override
    public void setPrice(double price) {
        super.setPrice(getBaseprice() + YardArea * YardPricePerMeter + getFloors() * FloorPremium);
    }
}
