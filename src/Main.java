import Controller.controller;
import Models.Users;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Users.setCurrentUser(new Users("reza" , "reza" , "ghazavi" , "1234"));
        controller ctr = new controller("start/hello");

    }
}