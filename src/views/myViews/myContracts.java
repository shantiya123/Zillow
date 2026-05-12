package views.myViews;

import Models.contracts.Contract;
import Models.contracts.contractType;
import Models.models;

import java.util.ArrayList;

public class myContracts extends myview {
    {
        ArrayList<Contract> myContracts= models.loadAll("Contracts");
        setOutput("This are all of your Contracts from the houses you've put for rent :");
        for (Contract ctt : myContracts){
            if (ctt.getThehouse().getOwner().getID().equals(user.getID()) && ctt.getContractType() == contractType.Rent){
                setOutput(ctt.getSimpleDetails());
                System.out.println("------------------------------------------");
            }
        }
        setOutput("This are all of your rented houses contracts :");
        for (Contract ctt : myContracts){
            try {
                if (ctt.getThehouse().getTenant().getID().equals(user.getID()) /*&& ctt.getContractType() == contractType.Rent*/){
                    setOutput(ctt.getSimpleDetails());
                    System.out.println("------------------------------------------");
                }
            }catch (Exception e){

            }

        }
        setOutput("You can see more details from each contract by Entering the exact ID \nID:");
        String id = Answer();
        Contract WantedContract = null;
        for(Contract i : myContracts){
            if (i.getID().equals(id))
                WantedContract = i;
        }
        if (WantedContract == null){
            setOutput("Sorry the id didn't match ");
            defaultRout("start/contracts");
        }else {
            setOutput("Contract's information's \n==============");
            setOutput(WantedContract.getDetails());
            while(true){
                setOutput("(c)Cancel the contract (It costs 1)\n(l)Get back to all contracts\n(h)get back to main page");
                String answer = Answer();
                if (answer.equals("c")){
                    if (user.getBallance() > 1){
                        user.decreaseBalance(1);
                        user.update();
                        WantedContract.DeActive();
                        WantedContract.update();
                        Redirect("start/contracts");
                        break;
                    }else{
                        setOutput("You don't have enough money for this action ");
                    }
                }else if (answer.equals("l")) {
                    Redirect("start/contracts");
                    break;
                }
                else if (answer.equals("h")){
                    Redirect("start/hello");
                    break;
                }
                else{
                    setOutput("Sorry , the Command didn't match ");
                }
            }



        }

    }
}
