package views;

import Models.House.house;
import Models.models;

import java.util.ArrayList;

public class Allhouses extends base {
     private ArrayList<house> allhouses = models.loadAll("House");
    {
        setOutput("List of all houses ");
        setOutput("====================");
        for(house i : allhouses){
            setOutput(i.getSimpleDetails());
        }
        setOutput("You can see more details from each hose by Entering the exact ID \nID:");
        String id = Answer();
        house wantedHouse = null;
        for(house i : allhouses){
            if (i.getID().equals(id))
                wantedHouse = i;
        }

        if (wantedHouse == null){
            setOutput("Sorry the id didn't match ");
            Redirect("start/allhouses");
        }else {
            setOutput("house's information's \n==============");
            setOutput(wantedHouse.getDetials());
        }
        




    }
}
