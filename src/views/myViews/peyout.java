package views.myViews;

import views.base;

public class peyout extends myview {
    {
        setOutput("your balance :" + user.getBallance());
        setOutput("How much do you wanna pay? :");
        user.increaseBallance(Integer.parseInt(Answer()));
        Redirect("start/profile");
    }
}
