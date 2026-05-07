package Models;

import Models.House.house;

import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Scanner;

public class Users extends models{
    private static Users currentUser;

    private String username;
    private String first_name;
    private String last_name;
    private String password;
    private int ballance;

    public int getBallance() {
        return ballance;
    }

    public void setBallance(int ballance) {
        this.ballance = ballance;
    }

    public Users(String username, String first_name, String last_name, String password) {
        this.username = username;
        this.first_name = first_name;
        this.last_name = last_name;
        this.password = password;
        setID();
    }

    public static void setCurrentUser(Users currentUser) {
        Users.currentUser = currentUser;
    }

    @Override
    public void save() {
        ArrayList<Users> users = loadAll("Users");
        users.add(this);
//        for (Users i : users)
//            System.out.println("kir " + i.getName());
        saveAll(users , "Users");
//        for (Users i : users)
//            System.out.println("kir 2" + i.getName());
//        System.out.println("parsa has been saved ");
    }

    public String getName() {
        return this.first_name + " " + this.last_name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void increaseBallance(int amount){
        this.ballance += amount;
    }

    public String getPassword() {
        return password;
    }

    public static Users getCurrentUser() {
        return currentUser;
    }

}
