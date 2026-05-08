package Models;

import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;

public abstract class models implements Serializable {
    protected String ID;
    private static final long serialVersionUID = 1L;
    protected String dbfile;
    public String getID() {
        return ID;
    }

    public void setDbfile(String dbfile) {
        this.dbfile = dbfile;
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

    public static <T> void saveAll(ArrayList<T> list, String filename) {
        try (
                ObjectOutputStream oos =
                        new ObjectOutputStream(
                                new FileOutputStream(filename))
        ) {
            oos.writeObject(list);
            //System.out.println("Success");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getDbfile() {
        return dbfile;
    }

    public static <T> ArrayList<T> loadAll(String filename) {
        //System.out.println(" Louading from :" + new File(filename).getAbsolutePath());
        try (
                ObjectInputStream ois =
                        new ObjectInputStream(
                                new FileInputStream(filename)
                        )
        ) {
            return (ArrayList<T>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    abstract public void save();
    abstract public void delete();
    abstract public void update();

}
