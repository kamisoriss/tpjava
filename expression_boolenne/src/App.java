import java.util.InputMismatchException;
import java.util.Scanner;
public class App 
{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception 
    {
        exercice6();
    }
    public static void exercice1() 
    {
        int i=10,j=20,k=3,l=8,m=4,n=20 ;
        boolean b ;
        b=(i>j) ; // l’expression logique (i>j) est évaluée. Le résultat est affecté à b
                  //b = false
        System.out.println(b);
        b=(j==(n-i)) ; // une expression logique peut comporter des calculs (n-i)
        //b = false
        System.out.println(b);
        b=(i<j) || (j==k) ;
        //b = true
        System.out.println(b);
        b=(i<j)&&(k>l) ;
        //b = false
        System.out.println(b);
        b= !((i<j)&&(k>l)) ;
        //b = true
        System.out.println(b);
        b= (i!=j) ;
        //b = true
        System.out.println(b);
    }
    public static void exercice2() 
    {
        int montantfact ;
        byte remise ;
        remise=10 ;
        System.out.println("saisir le montant de la facture");
        montantfact=sc.nextInt();
        if (montantfact>800)
        {
            montantfact=montantfact-(montantfact*remise/100) ;
            System.out.println(montantfact);
        }
        else
        {
            System.out.println(montantfact);
        }
    }
    public static void exercice3() 
    {
        int nb;
        nb = sc.nextInt();
        if (nb > 2 && nb < 20) 
        {
            System.out.println("Le nombre est compris entre 2 et 20");
        } 
        else 
        {
            System.out.println("Le nombre n'est pas compris entre 2 et 20");
        }
    }
    public static void exercice4() 
    {
        int nb;
        System.out.println("saisir un nombre:  ");
        nb = sc.nextInt();
        if (nb > 0 && nb < 100)
        {
            System.out.println("Le nombre est compris entre 0 et 100");
        }
        else
        {
            System.out.println("Le nombre n'est pas compris entre 0 et 100");
        }
        if (nb < 0 && nb > 100) 
        {
            System.out.println("Le nombre n'est pas compris entre 0 et 100");
        }
        else 
        {
            System.out.println("Le nombre est compris entre 0 et 100");
        }
        if (nb < -100 || (nb > 0 && nb < 100) || (nb > 300 && nb < 400))
        {
            System.out.println("Le nombre est compris entre -100 0 ou entre 0 et 100 ou entre 300 et 400");
        }
        else 
        {
            System.out.println("Le nombre n'est pas compris entre -100 0 ou entre 0 et 100 ou ebtre 300 et 400");
        }
    }
    public static void exercice5() 
    {
        int n;
        n = sc.nextInt();
        if (n>=0)
        {
            System.out.println("Le nombre est positif");
        }
        else
        {
            System.out.println("Le nombre est négatif");
        }
    }
    public static void exercice6() 
    {
        int nb1,nb2;
        String operation;
        nb1 = sc.nextInt();
        nb2 = sc.nextInt();
        operation=sc.next();
        while (operation == "s" || operation == "S" || operation == "m" || operation == "M" || operation == "d" || operation == "D") 
        {
            try 
            {
                if (operation == "s" || operation == "S") 
                {
                    System.out.println(nb1 + nb2);
                } 
                else if (operation == "m" || operation == "M") 
                {
                    System.out.println(nb1 * nb2);
                } 
                else if (operation == "d" || operation == "D") 
                {
                    System.out.println(nb1 / nb2);
                }
            } 
                System.out.println("la lettre doit être S,s,m,M,d ou D: ");
        }
    }
}
