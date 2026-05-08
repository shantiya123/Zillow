package Controller;

public class output {
    private String s;

    public output(String s) throws InterruptedException {
        this.s = s;
        System.out.println(this.s);
    }
    {
       // outputEffect(this.s);
    }
    private void outputEffect(String text) throws InterruptedException {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            Thread.sleep(200);
        }
        System.out.println();
    }

   /* public void print() throws InterruptedException {
        this.outputEffect(this.s);
    }*/
}
