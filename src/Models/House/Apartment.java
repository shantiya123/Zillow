package Models.House;

import Models.Users;

public class Apartment extends house{
    public Apartment(int area, int rooms, int bathrooms, int floors, int home_erea, Users owner, situation situation ) {
        super(area,rooms,bathrooms,floors,home_erea,owner, situation);
        super.setBasePrice();
        CalculatePrice();
    }

    @Override
    public void CalculatePrice() {
        setPrice(this.getBaseprice() * (1 + 0.03 * getBedrooms() * (1 + 0.01 * this.getFloors())));
    }

    @Override
    public String getDetials() {
        return "Owner : " + this.getOwner().getName() +
                "\nArea : " + this.getArea() + "\nBedrooms : " + this.getBedrooms() +
                "\nBathrooms :" + this.getBathrooms() + "\nFloors : " + this.getFloors() +
                "\nHome Area : " + this.getHome_erea()+ "\nAnd the price is :" + this.getPrice();


    }
}
