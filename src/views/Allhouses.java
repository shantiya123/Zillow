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

        for (house i : allhouses) {
            if (i.getSituation() != null && i.isImmediateSale()) {
                setOutput(i.getSimpleDetails());
                setOutput("Immediate sale !!!!");
                switch (i.getSituation()){
                    case Just_for_rent -> System.out.println("This house is for rent only");
                    case Just_for_Sale -> System.out.println("This house is for sale only");
                    case Both_sale_and_rent -> System.out.println("This house is for both rent and sale");
                }
                setOutput("------------------------------------------------------");
            }
        }


        for (house i : allhouses) {
            if (i.getSituation() != null && !(i.isImmediateSale())) {
                setOutput(i.getSimpleDetails());
                switch (i.getSituation()){
                    case Just_for_rent -> System.out.println("This house is for rent only");
                    case Just_for_Sale -> System.out.println("This house is for sale only");
                    case Both_sale_and_rent -> System.out.println("This house is for both rent and sale");
                }
                setOutput("------------------------------------------------------");
            }
        }

        setOutput("You can see more details from each hose by Entering the exact ID \nID:");
        String id = Answer();
        house wantedHouse = null;
        for (house i : allhouses) {
            if (i.getID().equals(id))
                wantedHouse = i;
        }

        if (wantedHouse == null) {
            setOutput("Sorry the id didn't match ");
            defaultRout("start/allhouses");


        } else {
            setOutput("house's information's \n==============");
            setOutput(wantedHouse.getDetials());
        }
        if (wantedHouse.getOwner() == Users.getCurrentUser()) {
            setOutput("This is your own property ");
            defaultRout("start/allhouses");
        } else {

            while (true) {
                setOutput("Choose an Option :\n(b)BUY \n(r)Rent\n(l)get back to list \n(h)get back to the main page");
                String answer = Answer();
                Contract contract = new Contract(Users.getCurrentUser(), wantedHouse);
                if (answer.equals("b")) {
                    if (wantedHouse.getSituation() == situation.Both_sale_and_rent || wantedHouse.getSituation() == situation.Just_for_Sale) {
                        if (Users.getCurrentUser().getBallance() >= wantedHouse.getPrice()) {
                            contract.Buy();
                            contract.save();
                            setOutput("The house is yours \tEnjoy it :)");
                            defaultRout("start/allhouses");
                            break;
                        } else {
                            Users user = Users.getCurrentUser();
                            setOutput("Sorry , Your budget is not enough");
                            setOutput("your balance :" + user.getBallance());
                            setOutput("How much do you wanna pay? :");
                            user.increaseBalance(Integer.parseInt(Answer()));
                            user.update();
                            setOutput("Your wallet charged .");
                            continue;
                        }

                    } else {
                        setOutput("Sorry this house is not for sale");
                        setOutput("But there is no problem \nWe will fix it for you (> -)\nOnly pay 3000\n(y)Yes/(n)No thanks");
                        if (Answer().equals("y")){
                            Users.getCurrentUser().decreaseBalance(3000);
                            Users.getCurrentUser().update();
                            wantedHouse.setSituation(situation.Just_for_Sale);
                        }

                    }
                } else if (answer.equals("r")) {
                    if (wantedHouse.getSituation() == situation.Both_sale_and_rent || wantedHouse.getSituation() == situation.Just_for_rent) {
                        contract.rent();
                        contract.save();
                        setOutput("You got the house \tEnjoy it :)");
                        defaultRout("start/allhouses");
                        break;
                    } else
                        setOutput("Sorry this house is not for rent");
                } else if (answer.equals("l")) {
                    Redirect("start/allhouses");
                    break;
                } else if (answer.equals("h")) {
                    Redirect("start/hello");
                } else {
                    setOutput("Sorry ,unknown command!");
                }

            }

        }


    }
}
