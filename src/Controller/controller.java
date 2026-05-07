package Controller;

import java.util.ArrayList;

public class controller {
    private static String lastpath;
    private static controller lastcontroler;
    public String path;
    private String output;

    public static ArrayList<controller> History = new ArrayList<>();

    public controller(String path) {
        this.path = path;
        if(path != null)
            setLastpath(path);
        //System.out.println("I've set the path " + getLastpath());
       // System.out.println(this.path);
        Router router = new Router(this.path);
       // System.out.println(router);
    }

    public static void setLastpath(String lastpath) {
        controller.lastpath = lastpath;
    }

    public static String getLastpath() {
        return lastpath;
    }

    public static void setLastcontroler(controller lastcontroler) {
        controller.lastcontroler = lastcontroler;
    }

    public static controller getLastcontroler() {
        return lastcontroler;
    }

    public String getPath() {
        return path;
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
}
