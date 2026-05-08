package Models;

import Models.House.Apartment;
import Models.House.house;
import Models.House.situation;

import java.util.ArrayList;

public class testModels {
    public static void main(String[] args) {
//        Users u = new Users("reza" , "1234");
//        ArrayList<Users> users = new ArrayList<>();
//        users.add(u);
//       // users.add(new Users("Arian","1234"));
//        //users.add(new Users("Ali" , "4561"));
//        //Users.saveAll(users , "DB.Users");
//        Users parsa = new Users("Parsa" , "5126");
//        parsa.save();
        //Users reza = new Users("reza" , "reza " , "Ghazavi" , "1234");
        //reza.save();

//
//        Users kia = new Users("Kia" , "kiarash","Nematbakhsh" , "123456" );
//        //kia.save();
//        reza.delete();

        Users ali = new Users("alll" , "AAAAalirezaaaa" , "Talebi" , "5126");
        ali.save();
//        ArrayList<Users> users1 = Users.loadAll("Users");
//        for (Users i : users1){
//            System.out.println(i.getName());
//        }
//        ali.setFirst_name("BBBBalirezaaaa");
//        ali.update();
//        ArrayList<Users> users2 = Users.loadAll("Users");
//        for (Users i : users2){
//            System.out.println(i.getName());
//        }
//
        Apartment a = new Apartment(100 , 2 ,1,1,1,ali, situation.Just_for_Sale);
        a.save();
        ArrayList<house> houses = house.loadAll("House");
        for (house i : houses){
            System.out.println(i.getSimpleDetails());
        }
        a.delete();
        ArrayList<house> houses2 = house.loadAll("House");
        for (house i : houses2){
            System.out.println(i.getSimpleDetails());
        }
    }
}
