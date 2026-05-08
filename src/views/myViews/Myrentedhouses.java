package views.myViews;

import Models.House.house;
import views.base;

public class Myrentedhouses extends myview {
    {
        house wantedhouse = ListDetails(MyrentedHouses);
        setOutput("Enter (p) to return to profile or (h) to return to the hello page ");

        while(true){
            String answer = Answer();
            if (answer.equals("p")){
                Redirect("start/profile");
                break;
            } else if (answer.equals("h")) {
                Redirect("start/hello");
            }
        }
    }
}
