import java.util.Scanner;
public class TPNote1
{
    public static Scanner sc;
    public static void main(String[] args) 
    {
        sc = new Scanner(System.in);
        exercice3();
    }
    public static void exercice1()
    {
        float Diam,H,PrixEau;
        System.out.println("Surface de la picine");
        Diam = sc.nextFloat();
        float Surface = (float) (3.14F*(Diam/21)*(Diam/2));
        System.out.println("Hauteur de la picine");
        H=sc.nextFloat();
        float Vol = Surface*H;
        System.out.println("Prix d'un m3 d'eau");
        PrixEau = sc.nextFloat();
        float Prix = Vol*PrixEau;
        System.out.println("picine de : "+Vol+"m3 et sont prix de: "+Prix+"euro");
    }
     public static void exercice2()
    {
        float prixK=0.1740F;
        System.out.println("conssomation 2024");
        float K = sc.nextFloat();
        System.out.println("prix pour 2024: "+K*prixK+"euro prix pour 2025: "+(K*20*100)*prixK+"euro");

    }
     public static void exercice3()
    {
        float prixK=0.1740F;
        System.out.println("conssomation pour aout ");
        float Kaout = sc.nextFloat();
        System.out.println("conssomation pour septembre");
        float Ksept = sc.nextFloat();
        System.out.println( Kaout*prixK+"euro prix pour aout 2025: "+Ksept*prixK+"euro prix pour septembre 2025: ");
    }
}
