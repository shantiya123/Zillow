package Models;

import java.util.ArrayList;

public class Users extends models{
    private static final long serialVersionUID = 1L;
    private static Users currentUser;

    private String username;
    private String first_name;
    private String last_name;
    private String password;
    private double ballance;

    public double getBallance() {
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
        setDbfile("Users");
    }

    public static void setCurrentUser(Users currentUser) {
        Users.currentUser = currentUser;
    }

    @Override
    public void save() {
        //System.out.println("fuck");
        //System.out.println("I'm fucking saving " + this.getUsername());
        ArrayList<Users> users = loadAll(getDbfile());
        //for (Users i : users)

        users.add(this);
        saveAll(users , getDbfile());
    }

    @Override
    public void delete() {
        ArrayList<Users> users = loadAll(getDbfile());
        Users deleteItem = null;
      //  System.out.println("my ID :"+ this.getID());
        for (Users i: users){
        //    System.out.println("ID :::" + i.getID());
            if (i.getID().equals(this.getID())){
          //      System.out.println("fuck");
                deleteItem = i;

            }
        }
        users.remove(deleteItem);
        saveAll(users , getDbfile());
    }

    @Override
    public void update() {
        this.delete();
        this.save();
    }

    public String getName() {
        return this.first_name + " " + this.last_name;
    }

    public String getUsername() {
        return username;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void increaseBalance(double amount){
        this.ballance += amount;
    }

    public void decreaseBalance(double amount) {this.ballance -= amount;}

    public String getPassword() {
        return password;
    }

    public static Users getCurrentUser() {
        return currentUser;
    }

}
