package Models.House;

import Models.Users;

public class Penthouse extends house{
    private double TerraceArea;
    private static double LuxuryCoefficient = 1.5;
    private double TerracePricePerMeter = 40;


    public Penthouse(int area, int rooms, int bathrooms,
                     int floors, int home_erea, Users owner, situation situation , double TerraceArea ) {
        super(area, rooms, bathrooms, floors, home_erea, owner, situation);
        this.TerraceArea = TerraceArea;

    }



}
