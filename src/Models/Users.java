package Models;

import java.util.ArrayList;
import java.util.Scanner;

public class Users extends models{
    private static Users currentUser;

    private String name;
    private String password;

    public Users(String name, String password) {
        this.name = name;
        this.password = password;
        setID();
    }

    public static void setCurrentUser(Users currentUser) {
        Users.currentUser = currentUser;
    }

    /*@Override
    public Users get(String username) {
        //TODO: after creating the database
        return null;
    }*/

    @Override
    public void save() {
        ArrayList<Users> users = loadAll("Users");
        users.add(this);
        for (Users i : users)
            System.out.println("kir " + i.getName());
        saveAll(users , "Users");
        for (Users i : users)
            System.out.println("kir 2" + i.getName());
        System.out.println("parsa has been saved ");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }
}
