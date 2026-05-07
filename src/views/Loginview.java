package views;

import Models.Users;

import java.util.ArrayList;

public class Loginview extends base {
    {
        setOutput("Login page");
        setOutput("Enter your username :");
        String username = Answer();
        setOutput("Enter your Password :");
        String password = Answer();
        ArrayList<Users> users= Users.loadAll("Users");
        for (Users i : users){
            if (i.getName().equals(username) && i.getPassword().equals(password)){
                setOutput("Logged in");
                //Users.setCurrentUser(i);
                Redirect("start/Hello");
            }
            else{
                setOutput("User name or password is incorrect \n choose and action \n (s)Sign-up \n (l)log-in");
                addcommand("s" , "start/signup");
                addcommand("l" , "start/login");
                RedirectbyCommand(Answer());
            }
        }

    }
}
