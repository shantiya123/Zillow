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
            if(i.getTenant() != null && i.getTenant().equals(user))
                MyrentedHouses.add(i);
        }

        for (house i : AllHouses) {
            if (i.getOwner().equals(user) && i.getSituation() != null)
                MyForSaleHouses.add(i);
        }

    }

    public house ListDetails(ArrayList<house> houses){
        for (house h : houses){
            setOutput(h.getSimpleDetails());
        }
        setOutput("You can see more details from each hose by Entering the exact ID \nID:");
        String id = Answer();
        house wantedHouse = null;
        for(house i : houses){
            if (i.getID().equals(id))
                wantedHouse = i;
        }
        if (wantedHouse == null){
            setOutput("Sorry the id didn't match ");
            Redirect("start/Myhouses");
        }else {
            setOutput("house's information's \n==============");
            setOutput(wantedHouse.getDetials());
        }
        return wantedHouse;
    }

}
