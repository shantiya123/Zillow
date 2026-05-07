package views.myViews;

import Models.Users;
import views.base;

public class Profile extends base {

    {
        Users user =Users.getCurrentUser();
        setOutput("Hi there "+ user.getName());
        setOutput("Your balance :" + user.getBallance());
        setOutput("Choose an action :");
        setOutput("(i)Increase your balance : \n(c)Visit your contracts \n(r)Your rented houses \n(f)Your For sale houses\n(o)My houses");
        addcommand("i" , "start/payout");
        addcommand("c" , "start/contracts");
        addcommand("r" , "start/Myrentedhouses");
        addcommand("f" , "start/Forsalehouses");
        addcommand("o" , "start/Myhouses");
        RedirectbyCommand(Answer());
    }
}
