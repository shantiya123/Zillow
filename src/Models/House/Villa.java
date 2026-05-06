package Models.House;

import Models.Users;

public class Villa extends house{
    private static double YardPricePerMeter = 40_000_000;
    private static int FloorPremium = 60_000_000;
    private int YardArea;


    public Villa(int area, int rooms, int bathrooms, int floors,
                 int home_erea, Users owner, situation situation ,int YardArea ) {
        super(area, rooms, bathrooms, floors, home_erea, owner, situation);
        this.YardArea = YardArea;
        CalculatePrice();
    }

    @Override
    public void CalculatePrice() {
        setPrice(getBaseprice() + YardArea * YardPricePerMeter + getFloors() * FloorPremium);
    }
}
