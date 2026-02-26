import java.util.Scanner;
import romainjava.*;
public class App {
    public static void main(String[] args) throws Exception 
    {
        Scanner sc = new Scanner(System.in);
        int choix = sc.nextInt();
        switch (choix) 
        {
            case 1:
                exercice1();
            case 2:exercice2();
            default:
                System.out.println("choix invalide fin ");
                sc.close();
        }
    }
    public static void exercice1()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("votre prénom: ");
        String prenom = sc.nextLine();
        System.out.print("votre nom: ");
        String nom = sc.nextLine();
        String pseudo = "";
        pseudo = Fonction.creePseudo(prenom,nom);
        System.out.println("votre pseudo est: "+pseudo);
        sc.close();
    }
    public static void exercice2()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("saisir mot de passe");
        String password = sc.nextLine();
  
        if(Fonction.verifierpassword(password))
            System.out.println("password OK");
        else
            System.out.println("password incorrect");
        sc.close();
    }
}
