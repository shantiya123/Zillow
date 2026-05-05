package Controller;

import java.util.ArrayList;

public class controller {
    public static String path;
    private String input;
    private String output;

    public static ArrayList<controller> History = new ArrayList<>();

    public controller(String input) {
        this.input = input;
        path += "/" + input;
        Router router = new Router(path);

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

}
