package views;

import Models.House.*;
import Models.Users;

import java.util.*;

public class addAnewHouse extends base{
    {
        List<String> baseInformation = new ArrayList<>(Arrays.asList(""));
        setOutput("OK let's add a new house ");
        setOutput("which one do you have ? \n (1) Apartment \n (2) Penthouse \n (3) Villa");
        type housetype = null;
        switch (Answer()){
            case "1":housetype = type.Apartment;
                    break;
            case "2":housetype = type.Penthouse;
                    break;
            case "3":housetype = type.Villa;
                    break;
        }


        setOutput("What do you wanna do with your property ? \n (1)Just for rent \n (2)Just for sale \n (3)Both sale and Rent");
        situation situ = null;
        switch (Answer()){
            case "1":
                situ = situation.Just_for_rent;
                break;
            case "2":
                situ = situation.Just_for_Sale;
                break;
            case "3":
                situ = situation.Both_sale_and_rent;
                break;
        }


        setOutput("Enter the area :");
        int Area = Validator.areaValidator();
        setOutput("How many bedrooms do you have ?:");
        int bedrooms = Validator.roomfloorValidator();
        setOutput("And how many bathrooms ? :");
        int bathrooms = Validator.roomfloorValidator();
        setOutput("Enter the number of floors :");
        int floors = Validator.roomfloorValidator();
        setOutput("In which erea are you ?:");
        int home_erea = Validator.HomeareaValidator();

        house thehouse = null;
        Double price = null;
        if (housetype == type.Apartment){
            Apartment apartment = new Apartment(Area , bedrooms , bathrooms , floors ,home_erea , Users.getCurrentUser() , situ);
            thehouse = apartment;
//            if(ims.equals("y"))
//                apartment.setImmediateSale();
            //apartment.save();
            price = apartment.getPrice();
        } else if (housetype == type.Villa) {
            setOutput("Enter the erea of the yard ");
            int YardErea = Validator.yardareaValidator();
            Villa villa = new Villa(Area , bedrooms , bathrooms , floors ,home_erea , Users.getCurrentUser() , situ , YardErea);
//            if(ims.equals("y"))
//                villa.setImmediateSale();
            thehouse = villa;
            //villa.save();
            price = villa.getPrice();
        } else if (housetype == type.Penthouse) {
            setOutput("Enter the area of the terrace");
            double TeraceErea = Validator.yardareaValidator();
            Penthouse penthouse = new Penthouse(Area , bedrooms , bathrooms , floors ,home_erea , Users.getCurrentUser() , situ , TeraceErea);
            thehouse = penthouse;
//            if(ims.equals("y"))
//                penthouse.setImmediateSale();
            //penthouse.save();
            price = penthouse.getPrice();
        }
        setOutput("The price of your property will be :" + price.toString());
        setOutput("your property has been Registered");
        setOutput("Do you wanna put it for immediate sale ?\n" +
                "You can sale the property to real estate with 90% of price and give you money right now!!!" +
                "\n(y)Yes/(n)No");
//
//        ArrayList<house> allhouses = house.loadAll("House");
//        house the_house = allhouses.get(allhouses.toArray().length);
        //System.out.println("kiiiiir" + thehouse.getSimpleDetails());
        String ims = Answer();
        if (ims.equals("y")) {
            thehouse.immediateSale();
            thehouse.save();
        }else{
            thehouse.save();
        }
        Redirect("start/profile");
    }

}
