package views;

import Models.House.*;
import Models.Users;

import java.util.*;

public class addAnewHouse extends base{
    {
        //Map<String , Class<? extends house>> hosetype = new HashMap<>();
        List<String> baseInformation = new ArrayList<>(Arrays.asList(""));
        setOutput("OK let's add a new house ");
        setOutput("which one do you have ? \n (1) Apartment \n (2) Penthouse \n (3) Villa");
        type housetype = null;
        switch (Answer()){
            case "1":housetype = type.Apartment;
            case "2":housetype = type.Penthouse;
            case "3":housetype = type.Villa;
        }


        setOutput("What do you wanna do with your property ? \n (1)Just for rent \n (2)Just for sale \n (3)Both sale and Rent");
        situation situ = null;
        switch (Answer()){
            case "1":
                situ = situation.Just_for_rent;
            case "2":
                situ = situation.Just_for_Sale;
            case "3":
                situ = situation.Both_sale_and_rent;
            //default:
              //  Redirect("start/AddHouse");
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
        setOutput("Do you wanna put it for immediate sale ?It costs 1\n(y)Yes/(n)No");
        String ims = Answer();
        if (ims.equals("y")){
            if (Users.getCurrentUser().getBallance() > 1)
                Users.getCurrentUser().decreaseBalance(1);
            else{
                setOutput("Sorry you don't have enough budget fo this action ");
                ims = "n";
            }
        }
        Double price = null;
        //Users u = new Users("admin" , "reza","ghazavi" , "1234");
        if (housetype == type.Apartment){
            Apartment apartment = new Apartment(Area , bedrooms , bathrooms , floors ,home_erea , Users.getCurrentUser() , situ);
            if(ims.equals("y"))
                apartment.setImmediateSale();
            apartment.save();
            price = apartment.getPrice();
        } else if (housetype == type.Villa) {
            setOutput("Enter the erea of the yard ");
            int YardErea = Validator.yardareaValidator();
            Villa villa = new Villa(Area , bedrooms , bathrooms , floors ,home_erea , Users.getCurrentUser() , situ , YardErea);
            if(ims.equals("y"))
                villa.setImmediateSale();

            villa.save();
            price = villa.getPrice();
        } else if (housetype == type.Penthouse) {
            setOutput("Enter the area of the terrace");
            double TeraceErea = Validator.areaValidator();
            Penthouse penthouse = new Penthouse(Area , bedrooms , bathrooms , floors ,home_erea , Users.getCurrentUser() , situ , TeraceErea);
            if(ims.equals("y"))
                penthouse.setImmediateSale();
            penthouse.save();
            price = penthouse.getPrice();
        }
        setOutput("The price of your property will be :" + price.toString());

        setOutput("your property has been Registered");

        Redirect("start/profile");
    }

}
