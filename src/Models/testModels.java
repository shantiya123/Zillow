package Models;

import Controller.PasswordHash;
import Models.House.*;
import Models.contracts.Contract;
import views.Validator;
import views.base;

import java.util.ArrayList;

public class testModels {

    public static void main(String[] args) throws InterruptedException {
        Users ali = new Users("a" , "a " , "a" , "a");
//        Apartment a = new Apartment(100 , 2 ,1,1,1,ali, situation.Just_for_Sale);
        ArrayList<Users> houses= house.loadAll("Users");
        for (Users i : houses)
            System.out.println(i.getPassword());
//        Villa villa = new Villa(100 , 2 , 3 , 1 , 2,ali , situation.Just_for_Sale , 20);
//        System.out.println(villa.getBaseprice());
//        System.out.println(villa.getPrice());
//        System.out.println(base.hashpassword("String"));

    }
}
