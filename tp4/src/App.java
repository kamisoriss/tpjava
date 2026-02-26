import java.time.Instant;
import java.util.Scanner;
public class App 
{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        int choix;
        System.out.println("choisir un exercice (1-4)");
        choix = sc.nextInt();
        switch (choix) {
            case 1:
                System.out.println("vous avez choisi l'option 1");
                exercice1();
                break;
            case 2:
                System.out.println("vous avez choisi l'option 2");
                exercice2();
                break;
            case 3:
                System.out.println("vous avez choisi l'option 3");
                exercice3();
                break;
            case 4:
                System.out.println("vous avez choisi l'option 4");
                exercice4();
                break;
            default:
                break;
        }
        
    }

    public static void exercice1() 
    {
        long s,m,h,j;
        long timeAujurdhui = Instant.now().toEpochMilli();
        long timeJO=1770404400000L;
        long diff=timeJO -timeAujurdhui ;   //des millisecondes
        System.out.println("il reste "+diff+" millisecondes ");
        long diff_s= diff / 1000;  //des secondes
       
//1. jour = 24 h
j =diff_s / 86400;
h = (diff_s % 86400) / 3600;
m = (diff_s % 86400)%3600/60;
s = (diff_s % 86400)%3600%60;
        System.out.println("il reste "+j+" jours "+ h+" heures "+ m+" minutes "+ s+" secondes ");

    }

    public static void exercice2()
    {
        sc=new Scanner(System.in);
        System.out.println("entrez un code postal : ");
        short codePostal=sc.nextShort();
        
    }
    public static void exercice3() 
    {
        
    }

    public static void exercice4() 
    {
        
    }
}
