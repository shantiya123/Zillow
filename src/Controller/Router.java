package Controller;

import views.*;
import views.myViews.*;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

public class Router {
    public static Map<String , Class<? extends base>> urlPatterns = new HashMap<>();
    private String path;

    public static void Register(String path , Class<? extends base> cbv){
        urlPatterns.put(path , cbv);
    }

    //URls
    {
        Register("start" , Home.class);
        Register("start/login" , Loginview.class);
        Register("start/signup" , SignupView.class);
        Register("start/AddHouse" , addAnewHouse.class);
        Register("start/hello" , Hello.class);
        Register("start/payout" , peyout.class);
        Register( "start/contracts", myContracts.class );
        Register("start/Myrentedhouses" , Myrentedhouses.class);
        Register("start/Forsalehouses" , MyAdvertizements.class);
        Register("start/Myhouses" , Myhouses.class);
        Register("start/profile" , Profile.class);
        Register("start/allhouses" , Allhouses.class);


    }


    public Router(String path) {
        this.path = path;

        try {
            Rout(path);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void Rout(String path) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        try{
            Class<? extends  base > controllerClass = urlPatterns.get(path);
           // System.out.println(urlPatterns.isEmpty());
            //System.out.println(urlPatterns.get("null/start/a"));
            if (controllerClass == null) {
                base.setOutput("Sorry I couldn't recognize your command \ncall (/h) for returning to home");
                String answeragain = base.Answer();
                base.Redirect(base.lastcommands.get(answeragain));

            }else {
                base cbv = controllerClass.getDeclaredConstructor().newInstance();
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

}
