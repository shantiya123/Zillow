package views;

import Models.Users;

import java.util.Map;

public class Hello extends base{
    {
        setOutput("Hi " + Users.getCurrentUser().getName());
        setOutput("In each step you can \nExit the program by (/e) \nLogout by (/lo)\nGet back here by (/h)\nBack to your last page by(/b)");
        System.out.println("<----------------------------------->");
        setOutput("what do you wanna do today? ");
        setOutput("(p) visit my profile \n(f) Foreclosed home for sale \n(l) All of the houses ");

        addcommand("p" , "start/profile");
        addcommand("f" , "start/AddHouse");
        addcommand("l" , "start/allhouses");

        RedirectbyCommand(Answer());
    }
}

