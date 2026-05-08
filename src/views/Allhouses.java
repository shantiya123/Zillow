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
        System.out.println("====================");
        for(house i : allhouses){
            if (i.getSituation() != null){
                setOutput(i.getSimpleDetails());
                setOutput("------------------------------------------------------");
            }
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
            defaultRout("start/allhouses");

        }else {
            setOutput("house's information's \n==============");
            setOutput(wantedHouse.getDetials());
        }
        setOutput("Choose an Option :\n(b)BUY \n(r)Rent\n(l)get back to list \n(h)get back to the main page");
        while(true){
            String answer = Answer();
            Contract contract = new Contract(Users.getCurrentUser() , wantedHouse);
            if (answer.equals("b")){
                if (wantedHouse.getSituation() == situation.Both_sale_and_rent || wantedHouse.getSituation() == situation.Just_for_Sale){
                    if (Users.getCurrentUser().getBallance() >= wantedHouse.getPrice()){
                        contract.Sale();
                        contract.save();
                        setOutput("The house is yours \tEnjoy it :)");
                        Redirect("start/allhouses");
                        break;
                    }else{
                        setOutput("Sorry , Your budget is not enough");
                        Redirect("start/peyout");
                        break;
                    }

                }else{
                    setOutput("Sorry this house is not for sale");
                }
            } else if (answer.equals("r")) {
                if (wantedHouse.getSituation() == situation.Both_sale_and_rent || wantedHouse.getSituation() == situation.Just_for_rent){
                    contract.rent();
                    contract.save();
                    setOutput("You got the house \tEnjoy it :)");
                    Redirect("start/Myrentedhouses");
                    break;
                }else
                    setOutput("Sorry this house is not for rent");
            } else if (answer.equals("l")) {
                Redirect("start/allhouses");
                break;
            } else if (answer.equals("h")) {
                Redirect("start/hello");
            } else{
                setOutput("Sorry ,unknown command!");
            }
                //


        }
        System.out.println("kiiiiiiir");

    }
}
