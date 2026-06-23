package views;

import Controller.controller;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public abstract class base {
    private static final Scanner sc = new Scanner(System.in);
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
       // System.out.println(outp);
//   ****>> remove the comment and run the effect :)))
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

    public static String hashpassword(String password){
        try{
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] hashedBytes = md.digest(password.getBytes());

            StringBuilder sb = new StringBuilder();

            for (byte b : hashedBytes)
                sb.append(String.format("%02x" , b));

            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

    }
}
