import Controller.controller;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        controller ctr = new controller("start");
        //controller.History.add(ctr);
        while(true){
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            controller ctr2 = new controller(input);
            controller.addtoHistory(ctr2);
           // System.out.println(Controller.controller.path);
           // System.out.println(controller.History.size());
        }
    }
}