package views;

import Models.Users;

import javax.naming.AuthenticationNotSupportedException;

public class SignupView extends base{
    {
        setOutput("signup\nchoose your username :");
        String username = Validator.usernameValidator();
        setOutput("what's your first name please?:");
        String first_name = Answer();
        setOutput("And What's your last name ?");
        String last_name = Answer();
        setOutput("Enter a password: ");
        String password = Validator.passwordValidator();
        password = hashpassword(password);
        Users user = new Users(username , first_name , last_name , password);
        user.save();
        setOutput("Account crated!!");
        Redirect("start/login");
    }
}
