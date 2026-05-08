package views;

import Models.House.house;
import Models.House.situation;
import Models.Users;
import Models.contracts.Contract;
import Models.models;

import java.util.ArrayList;

public class Allhouses extends base {
     private ArrayList<house> allhouses = models.loadAll("House");
    {
        setOutput("List of all houses ");
        setOutput("====================");
        for(house i : allhouses){
            if (i.getSituation() != null)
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
        setOutput("Choose an Option :\n(b)BUY \n(r)Rent\n(l)get back to list");
        while(true){
            Contract contract = new Contract(Users.getCurrentUser() , wantedHouse);
            if (Answer().equals("b")){
                if (wantedHouse.getSituation() == situation.both_sale_and_rent || wantedHouse.getSituation() == situation.Just_for_Sale){
                    contract.Sale();
                    contract.save();
                    setOutput("The house is yours \tEnjoy it :)");
                    Redirect("start/allhouses");
                    break;
                }else{
                    setOutput("Sorry this house is not for sale");
                }
            } else if (Answer().equals("r")) {
                if (wantedHouse.getSituation() == situation.both_sale_and_rent || wantedHouse.getSituation() == situation.Just_for_rent){
                    contract.rent();
                    contract.save();
                    setOutput("You got the house \tEnjoy it :)");
                    Redirect("start/Myrentedhouses");
                    break;
                }else
                    setOutput("Sorry this house is not for rent");
            } else if (Answer().equals("l")) {
                Redirect("start/allhouses");
                break;
            }else
                setOutput("Sorry ,unknown command!");

        }

    }
}
