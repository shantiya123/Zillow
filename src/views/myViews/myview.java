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
           // System.out.println(" --=====>>> owner :" + i.getOwner().getID() + " user "+user.getID());
            if (i.getOwner().getID().equals(user.getID()))
                Myhouses.add(i);
        }

        for (house i : AllHouses){
            if(i.getTenant() != null && i.getTenant().getID().equals(user.getID()))
                MyrentedHouses.add(i);
        }

        for (house i : AllHouses) {
            if (i.getOwner().getID().equals(user.getID()) && (i.getSituation() == situation.Both_sale_and_rent) || i.getSituation() == situation.Just_for_Sale)
                MyForSaleHouses.add(i);
        }

    }

    public house ListDetails(ArrayList<house> houses){
        //setOutput("fuck fuck fuck ");
        for (house h : Myhouses){
            setOutput(h.getSimpleDetails());
            System.out.println("-----------------------------------------------------------------");
        }
        setOutput("You can see more details from each house by Entering the exact ID \nID:");
        String id = Answer();
        house wantedHouse = null;
        for(house i : houses){
            if (i.getID().equals(id))
                wantedHouse = i;
        }
        if (wantedHouse == null){
            setOutput("Sorry the id didn't match ");
            defaultRout("start/Myhouses");
        }else {
            setOutput("house's information's \n==============");
            setOutput(wantedHouse.getDetials());
        }
        return wantedHouse;
    }

}
