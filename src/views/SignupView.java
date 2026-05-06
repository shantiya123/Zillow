package views;

import Models.Users;

import javax.naming.AuthenticationNotSupportedException;

public class SignupView extends base{
    {
        setOutput("signup\n choose your username :");

        String username = Answer();
        setOutput("Enter a password: ");
        String password = Answer();
        setOutput("Enter password again:");
        //TODO:create password validator
        Users user = new Users(username , password);
        user.save();
        setOutput("Account crated!!");
        Redirect("start/login");
    }
}
