package views.myViews;

public class peyout extends myview {
    {

        try{
            setOutput("your balance :" + user.getBallance());
            setOutput("How much do you wanna pay? :");
            user.increaseBalance(Integer.parseInt(Answer()));
            user.update();
            Redirect("start/profile");
        }catch (Exception e){
            setOutput("Sorry something wrong happened\n clarification : the amount must be lower than 1000000\nChoose an option");
            setOutput("(h)the main page \n(p)profile \n(b)back");
            addcommand("h","start/hello");
            addcommand("p" , "start/profile");
            addcommand("b" , "start/payout");
            String answer = Answer();
            RedirectbyCommand(answer);

        }

    }
}
