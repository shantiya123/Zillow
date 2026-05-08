package views;

import Controller.controller;
import Controller.output;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public abstract class base {
    private Map<String , String> commands = new HashMap<>();
    public static Map<String , String> lastcommands = new HashMap<>();
    {
        commands.put("/E" , "Exit");
        commands.put("/lo" , "start");
        commands.put("/h" , "start/help");

    }
    public static void setOutput(String outp){
        output output = new output(outp);
    };
    public static void Redirect(String path){
        //System.out.println(path);
        controller ctr = new controller(path);
    }
    public void RedirectbyCommand(String command){
        //lastcommands.clear();
        //lastcommands.putAll(commands);
        String path = commands.get(command);
        Redirect(path);
    }

    public static String Answer(){

        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
    protected void addcommand(String command , String path){
        commands.put(command , path);
    }
}
