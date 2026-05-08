package views.myViews;

public class peyout extends myview {
    {
        setOutput("your balance :" + user.getBallance());
        setOutput("How much do you wanna pay? :");
        user.increaseBalance(Integer.parseInt(Answer()));
        user.update();
        Redirect("start/profile");
    }
}
