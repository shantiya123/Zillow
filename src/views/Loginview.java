package views;

import Models.Users;

import java.util.ArrayList;

public class Loginview extends base {
    {
        setOutput("Login page");
        ArrayList<Users> users2 = Users.loadAll("Users");
//        for (Users i : users2){
//            System.out.println(i.getName());
//        }
        setOutput("Enter your username :");
        String username = Answer();
        setOutput("Enter your Password :");
        String password = Answer();
        System.out.println("=========== second");
//        for (Users i : users2){
//            System.out.println(i.getName());
//        }
        Users loggedinUser = null;
        for (Users i : users2){
        //    System.out.println(i.getName());
            if (i.getUsername().equals(username) && i.getPassword().equals(password)){
                loggedinUser = i;
                break;
            }
        }
        if (loggedinUser == null){
            setOutput("User name or password is incorrect \nchoose and action \n(s)Sign-up \n(l)log-in");
            addcommand("s" , "start/signup");
            addcommand("l" , "start/login");
            RedirectbyCommand(Answer());
        } else {
            Users.setCurrentUser(loggedinUser);
            setOutput("logged in !!!");
            Redirect("start/hello");
        }

    }
}
