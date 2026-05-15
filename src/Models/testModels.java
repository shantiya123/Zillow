package Models;

import Models.House.Apartment;
import Models.House.Penthouse;
import Models.House.house;
import Models.House.situation;
import Models.contracts.Contract;

import java.util.ArrayList;

public class testModels {
    private void outputEffect(String text) throws InterruptedException {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            Thread.sleep(50);

        }
        System.out.println();
    }
    public static void main(String[] args) throws InterruptedException {
        Users ali = new Users("a" , "a " , "a" , "a");
//        Apartment a = new Apartment(100 , 2 ,1,1,1,ali, situation.Just_for_Sale);
//        ArrayList<house> houses= house.loadAll("House");
//        for (house i : houses)
//            System.out.println(i.getSimpleDetails());
//          ArrayList<Contract> contracts = Contract.loadAll("Contracts");
//          for (Contract i : contracts)
//              System.out.println(i.getSimpleDetails());

    Penthouse pen = new Penthouse(200 , 3 , 2 , 5 , 1 , ali , situation.Just_for_Sale ,20);
    System.out.println(pen.getBaseprice());
    System.out.println(pen.getPrice());
    Apartment ap = new Apartment(200 , 3 , 2 , 4 , 2 , ali , situation.Both_sale_and_rent);
        System.out.println(ap.getBaseprice());
        System.out.println(ap.getPrice());
    }
}
