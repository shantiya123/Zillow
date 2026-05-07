package views;

import Models.Users;

public class Hello extends base{
    {
        setOutput("Hi " + Users.getCurrentUser().getName());
        setOutput("what do you wanna do today? ");
        setOutput("(p) visit my profile \n (f) Foreclosed home for sale \n (l) All of the houses ");
        addcommand("p" , "start/profile");
        addcommand("f" , "start/AddHouse");
        addcommand("l" , "start/All");
        RedirectbyCommand(Answer());
    }
}
