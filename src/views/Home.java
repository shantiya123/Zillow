package views;

import Controller.controller;

import java.util.Scanner;

public class Home extends base{
    {
        setOutput("choose an option  ((1)Login / (2)signUp");
        Scanner sc = new Scanner(System.in);
        String answer = sc.nextLine();
        if (answer.equals("1")){
            System.out.println("kir");
            Redirect("start/login");
        }

        else if(answer.equals("2"))
            Redirect("start/signup");
        else{
            System.out.println("kob kir ");
            Redirect("start");
        }

    }

}
