package views.myViews;

import Models.House.house;
import Models.House.situation;

public class Myhouses extends myview {
    {
        setOutput("These are all of your houses :");
        house Wantedhouse = ListDetails(Myhouses);
        situation situ = null;
        if (Wantedhouse.getSituation() == null){
            setOutput("Do you wanna do anything with your property ?\t(s)Put your property for sale" +
                    "\t(r)Set your property for rent " +
                    "\t(b)Set your property for both sale and rent");
            String answer = Answer();
            if (answer.equals("s"))
                situ = situation.Just_for_Sale;
            else if (answer.equals("r"))
                situ = situation.Just_for_rent;
            else if (answer.equals("b"))
                situ = situation.Both_sale_and_rent;
            else {
                setOutput("Sorry , unknown command ");
                Redirect("start/Myhouses");
            }
        }else{
            setOutput("Choose and action \t(d)Deleted your advertisement \t(l)Get back to list");
            String answer = Answer();
            if (answer.equals("d")){
                Wantedhouse.setSituation(null);
                Wantedhouse.update();
            }
            else if (answer.equals("l"))
                Redirect("start/Myhouses");
            else
                setOutput("Sorry , unknown command");
                Redirect("start/Myhouses");
        }

    }
}
