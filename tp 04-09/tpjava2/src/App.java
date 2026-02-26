import java.util.Scanner;
public class App
{
    public static Scanner sc = new Scanner (System.in);
    public  static void main(String[] args) throws Exception 
    {
        exercice4();
    }
    public static void exercice1()
    {
       // int  lon = 5;
        System.out.println();
    }
    public static void exercice2()
    {
        byte a = sc.nextByte();
        short b = sc.nextShort();
        int c = sc.nextInt();
        long d = sc.nextInt();
        float e = sc.nextFloat();
        double f = sc.nextDouble();
        boolean g = sc.nextBoolean();
       // char h = sc.next().charAt(3);
       String h = sc.nextLine();
       String i = sc.next();
        System.out.println(a+","+b+","+c+","+d+","+e+","+f+","+g+","+h+","+i);
    }
    public static void exercice3()
    {
        
    }
    public static void exercice4()
    {
        System.out.println("n1: ");
        byte n1 = sc.nextByte();
        System.out.println("n2: ");
        byte n2 = sc.nextByte();
        System.out.println("n3: ");
        byte n3 = sc.nextByte();
        
       System.out.println("n4: "); 
       byte n4 = sc.nextByte();
       System.out.println("n5: "); 
       byte n5 = sc.nextByte();
       byte somme = (byte) (n1+n2+n3+n4+n5);
       float moyenne = (float) (somme/5.0F);
       int moyenne2 = (somme /5)+1;
       System.out.println(moyenne);
       System.out.println(moyenne2);
       
       

    }
    public static void exercice5()
    {
        /*String nomentreprise = "lafarge";
        float prixtotal = sc.nextFloat();
        float dosageciment = 350.0F;
        System.out.print("epaisseur de la dalle en cm (15 à 35) : ");
        int epaisseurdale = sc.nextInt();
        float prixmcube = sc.nextFloat();
        int tauxtva = 20/100;
        float prixhtbeton = prixHTm3beton * volumebetonlivre;
        System.out.println("devis societer" + nomentreprise);
        System.out.println("pour une dalle de surface" + surfahabitation + "m²");
        System.out.println("pour une epaisseur de " + epaisseurdale + "cm");
        System.out.println("le volume nécessaire: " + volumebeton + "m3");
        System.out.println("soit l'équivalent de " + nbcamion + "camions");
        System.out.println("soit un volume réel facturé de " + volumebetonlivre);
        System.out.println("prix HT du transport à 140 par camion: " + prixtransport + "");
        System.out.println("prix ht du beton" + prixbeton);
        System.out.println("soit un prix total" + prixHTm3beton + "€");*/

    }
}