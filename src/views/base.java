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
        commands.put("/e" , "start/Exit");
        commands.put("/lo" , "start");
        commands.put("/h" , "start/hello");
        commands.put("/b" , controller.getLastpath());

    }
    public static void outputEffect(String text) throws InterruptedException {
        int time = 50;
        if (text.length() > 32)
            time = 40 * (40/text.length());
        for (char c : text.toCharArray()) {
            System.out.print(c);
            Thread.sleep(time);

        }
        System.out.println();
    }
    public static void setOutput(String outp) {
        try {
            outputEffect(outp);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public static void Redirect(String path){
        setOutput("===========================================");
        controller ctr = new controller(path);
    }
    public void RedirectbyCommand(String command){
        String path = commands.get(command);
        Redirect(path);
    }

    public static String Answer(){

        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
    protected void addcommand(String command, String path){

        commands.put(command , path);
    }
    public void defaultRout(String path){
        setOutput("(h)the main page \n(p)profile \n(b)back");
        addcommand("h","start/hello");
        addcommand("p" , "start/profile");
        addcommand("b" , path);
        String answer = Answer();
        RedirectbyCommand(answer);

    }
}
