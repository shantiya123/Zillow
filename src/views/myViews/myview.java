package views.myViews;

import Models.House.house;
import Models.House.situation;
import Models.Users;
import views.base;

import java.util.ArrayList;

public abstract class myview extends base {
    protected Users user = Users.getCurrentUser();
    protected ArrayList<house> AllHouses = house.loadAll("House");
    protected ArrayList<house> Myhouses = new ArrayList<>();
    protected ArrayList<house> MyrentedHouses = new ArrayList<>();
    protected ArrayList<house> MyForSaleHouses = new ArrayList<>();
    {
        for (house i : AllHouses){
            if (i.getOwner().equals(user))
                Myhouses.add(i);
        }

        for (house i : AllHouses){
            if(i.getTenant().equals(user))
                MyrentedHouses.add(i);
        }

        for (house i : AllHouses) {
            if (i.getOwner().equals(user) && i.getSituation() != null)
                MyForSaleHouses.add(i);
        }

    }

}
