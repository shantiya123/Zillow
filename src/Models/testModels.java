package Models;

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
//        Users riahi = new Users("riahi" , "123456");
//        riahi.save();
        Users kia = new Users("Kia" , "kiarash","Nematbakhsh" , "123456" );
        kia.save();
        ArrayList<Users> users1 = Users.loadAll("Users");
        for (Users i : users1){
            System.out.println(i.getName());
        }

    }
}
