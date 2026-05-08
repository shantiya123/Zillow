package views.myViews;

import Models.House.house;
import views.base;

public class MyAdvertizements extends myview {
    {
        house Wantedhouse = ListDetails(MyForSaleHouses);
        setOutput("Choose and action \t(d)Deleted your advertisement \t(l)Get back to list");
        String answer = Answer();
        if (answer.equals("d"))
            Wantedhouse.setSituation(null);
        else if (answer.equals("l"))
            Redirect("start/Forsalehouses");
        else
            setOutput("Sorry , unknown command");
        setOutput("start/Forsalehouses");
    }

}
