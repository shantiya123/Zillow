package Models.House;

import Models.Users;

public class Apartment extends house{
    public Apartment(int area, int rooms, int bathrooms, int floors, int home_erea, Users owner, situation situation ) {
        super(area,rooms,bathrooms,floors,home_erea,owner, situation);


    }

    @Override
    public void setPrice(double price) {
        super.setPrice(this.getBaseprice() * (1 + 0.3 * getBedrooms() * (1 + 0.01 * this.getFloors())));
    }
}
