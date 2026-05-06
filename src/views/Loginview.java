package views;

import Models.Users;

public class Loginview extends base {
    {
        setOutput("Login page");
        setOutput("Enter your username :");
        String username = Answer();
        setOutput("Enter your Password :");
        String password = Answer();
        //Users.setCurrentUser();
    }
}
