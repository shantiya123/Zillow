package Controller;

import java.util.ArrayList;

public class controller {
    public String path;
    private String output;

    public static ArrayList<controller> History = new ArrayList<>();

    public controller(String path) {
        this.path = path;
       // System.out.println(this.path);
        Router router = new Router(this.path);

       // System.out.println(router);
    }

    public void setOutput(String output) {
        this.output = output;
    }

    public String getOutput() {
        return output;
    }
    public static void addtoHistory(controller ctr){
        History.add(ctr);
    }
/*
    public static void Redirect( String newpath){
        this.path = newpath;
    }
    */

}
