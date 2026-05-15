package views;

import Models.Users;

import java.util.ArrayList;

public class Validator extends base{
    public static Integer areaValidator(){
        Integer finalAnswer ;
        while (true){
            try{
                Integer answer = Integer.parseInt(Answer());
                if (answer == null){
                    setOutput("This field cannot be empty");
                    continue;
                }if (answer > 40 && answer < 1000)
                    return answer;
                setOutput("The area must be between 40 & 1000");

            } catch (Exception e){
                setOutput("onValid input ");
            }
        }
    }

    public static Integer yardareaValidator(){
        Integer finalAnswer ;
        while (true){
            Integer answer = Integer.parseInt(Answer());
            if (answer == null){
                setOutput("This field cannot be empty");
                continue;
            }if (answer > 4 && answer < 500)
                return answer;
            setOutput("The area must be between 5 & 500");
        }
    }

    public static Integer roomfloorValidator(){
        Integer finalAnswer ;
        while (true){
            try{
                Integer answer = Integer.parseInt(Answer());
                if (answer == null){
                    setOutput("This field cannot be empty");
                    continue;
                }if (answer > 0 && answer < 20)
                    return answer;
                setOutput("The number must be between 1 & 20");
            }catch (Exception e){
                setOutput("InValid input ");
            }


        }
    }
    public static Integer HomeareaValidator(){
        Integer finalAnswer ;
        while (true){
            try{
                Integer answer = Integer.parseInt(Answer());
                if (answer == null){
                    setOutput("This field cannot be empty");
                    continue;
                }

                if (answer >= 1 && answer <= 5)
                    return answer;
                setOutput("The number must be between 1 & 5");
            }catch (Exception e){
                setOutput("InValid input ");
            }

        }
    }
    public static String passwordValidator(){
        while (true){
            try{
                String password1 = Answer();
                setOutput("Enter your password again :");
                String password2 = Answer();
                if (password1 == null){
                    setOutput("This field cannot be empty");
                    continue;
                }
                if (password2.equals(password1))
                    return password1;
                setOutput("password didn't match");
            }catch (Exception e){
                setOutput("InValid input ");
            }

        }
    }

    public static String usernameValidator(){
        while (true){
            try{
                String username = Answer();
                String user = null;
                ArrayList<Users> users = Users.loadAll("Users");
                for(Users i : users){
                    if (i.getUsername().equals(username))
                        user = username;
                }
                if (user != null){
                    setOutput("This username has been chosen , Choose another one");
                }else {
                    return username;
                }
            }catch (Exception e){
                e.printStackTrace();
                setOutput("Invalid input");
            }

        }
    }


}
