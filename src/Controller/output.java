package Controller;

public class output {
    private String s;

    public output(String s) {
        this.s = s;
        System.out.println(this.s);
    }
    {

    }
    private void outputEffect(String text) throws InterruptedException {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            Thread.sleep(200);
        }
        System.out.println();
    }


}
