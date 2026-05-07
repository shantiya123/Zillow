package views;

public class Home extends base{
    {
        setOutput("choose an option  ((1)Login \n (2)signUp");
        addcommand("1" , "start/login");
        addcommand("2" , "start/signup");
        RedirectbyCommand(Answer());

    }

}
