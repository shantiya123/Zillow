package Models;

import java.io.Serializable;

public abstract class models implements Serializable {
    protected String ID;

    public String getID() {
        return ID;
    }

    public models() {
        setID();
    }

    public void setID() {
        Long Time = System.nanoTime();
        String ID = Time.toString();
        ID = ID.substring(2, ID.length() - 2);
        this.ID = ID;
    }
    public abstract <T extends models> T get(String data);
    public void save(){
        //TODO: crate a save method after database
    }
}
