import Controller.controller;
import Models.Users;


//**********>> For better efficiency run the program with terminal
public class Main {
    public static void main(String[] args) {
        Users.setCurrentUser(new Users("reza" , "reza" , "ghazavi" , "1234"));
        controller ctr = new controller("start/AddHouse");
    }
}