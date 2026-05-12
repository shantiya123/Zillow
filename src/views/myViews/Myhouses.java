package views.myViews;

import Models.House.house;
import Models.House.situation;

public class Myhouses extends myview {
    {
        setOutput("These are all of your houses :");
        house Wantedhouse = ListDetails(Myhouses);
        situation situ = null;
        if (Wantedhouse.getSituation() == null){
            setOutput("Do you wanna do anything with your property ?\n(s)Put your property for sale" +
                    "\n(r)Set your property for rent " +
                    "\n(b)Set your property for both sale and rent");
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
        if (situ != null){
            Wantedhouse.setSituation(situ);
            defaultRout("start/Myhouses");
        }


        }else{
            setOutput("Choose and action \n(d)Deleted your advertisement \n(l)Get back to list");
            String answer = Answer();
            if (answer.equals("d")){
                Wantedhouse.setSituation(null);
                Wantedhouse.update();
                defaultRout("start/Myhouses");
            }
            else if (answer.equals("l"))
                Redirect("start/Myhouses");
            else
                setOutput("Sorry , unknown command");
                defaultRout("start/Myhouses");
        }

    }
}
