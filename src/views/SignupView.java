package views;

import Models.Users;

import javax.naming.AuthenticationNotSupportedException;

public class SignupView extends base{
    {
        setOutput("signup\n choose your username :");
        Answer();
        String username = answer;
        setOutput("Enter a password: ");
        Answer();
        String password = answer;
        setOutput("Enter password again:");
        Answer();
        //TODO:create password validator
        Users user = new Users(username , password);
        setOutput("Account crated!!");
        Redirect("start/login");
    }
}
