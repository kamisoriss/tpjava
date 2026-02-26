import java.time.Instant;
import java.util.Scanner;
public class App 
{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        int choix;
        System.out.println("choisir un exercice (1-5)");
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
            case 5:
                System.out.println("vous avez choisi l'option 5");
                exercice5();
                break;
        }
        
    }
    public static void exercice1() 
    {
        int nb,n;
        System.out.println("Entrez un nombre (saisir 0 pour arrêter): ");
        nb = sc.nextInt();
        while (nb != 0) 
            {
                n=nb*nb*nb;
                System.out.println("Le cube de "+nb+" est: "+n);
                System.out.println("Entrez un nombre (saisir 0 pour arrêter): ");
                nb = sc.nextInt();
            }
    }

    public static void exercice2()
    {
        int i;
        for (i = 1;i<100; )
        {
            i=i+i;
            System.out.println(i);
        }
    }
    public static void exercice3() 
    {
        int N;
        System.out.println("Entrez un nombre: ");
        N = sc.nextInt();
        for (int i = 1; i < N; ) 
        {
            i=i+i;
            System.out.println(i);
        }
    }

    public static void exercice4() 
    {
        short pin,dpin,i;
        System.out.println("définir un code PIN (4 chiffres): ");
        dpin = sc.nextShort();
        while (dpin<=0 || dpin>9999) 
            {
                System.out.println("saisir un code PIN à 4 chiffres: ");
                dpin = sc.nextShort();
            }
        System.out.println("Entrez votre code PIN (4 chiffres): ");
        pin = sc.nextShort();
        if (!(pin==dpin))
                {
                   for (i=0; i<4; i++ )
                    {
                        System.out.println("Code PIN incorrect. Veuillez réessayer: ");
                            pin = sc.nextShort();
                            if (pin==dpin)
                            {
                                break;
                            }
                    }
                }
        if (pin==dpin)
        System.out.println("Bienvenue");
        else
        System.out.println("accès refusé");
    }
    public static void exercice5() 
    {
        String rep;
        do {
            System.out.println("voulez-vous un café (O/N)? ");
            rep = sc.next().toUpperCase();
            if (rep.equals("O"))
            {
                System.out.println("Voici votre café");
            }
            else if (rep.equals("N")) 
                {
                    System.out.println("Pas de café pour vous");
                }
            else 
                    {
                        System.out.println("répondre par O ou N");
                        
                    }
        } while (!rep.equals("O") && !rep.equals("N"));
        
    }
}
