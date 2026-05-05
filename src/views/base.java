package views;

import Controller.controller;
import Controller.output;

public abstract class base {
    private String outp;

    public void setOutput(String outp){
        output output = new output(outp);
    };
    public void Redirect(String path){
        System.out.println(path);
        controller ctr = new controller(path);
    }
}
