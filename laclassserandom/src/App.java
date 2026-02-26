import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception 
    {
        Random r = new Random();
        int c = r.nextInt(10) ;
        long d = r.setSeed(10);
        System.out.println(c);
    }
}
