package views.myViews;

import Models.House.house;
import views.base;

public class Myrentedhouses extends myview {
    {
        house wantedhouse = ListDetails(MyrentedHouses);
        setOutput("Enter (p) to return to profile");

        while(true){
            String answer = Answer();
            if (answer.equals("p")){
                Redirect("start/profile");
                break;
            }
        }
    }
}
