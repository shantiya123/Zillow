package views;

import Controller.output;

public abstract class base {
    private String outp;
    public void setOutput(String outp){
        output output = new output(outp);
    };
}
