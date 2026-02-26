import java.util.Scanner;

public class iteration {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        System.out.println("Choisissez un exercice (1-4): ");
        int choix = sc.nextInt();
        switch (choix) {
            case 1:
                exercice1();
                break;
            case 2:
                exercice2();
                break;
            case 3:
                exercice3();
                break;
            case 4:
                exercice4();
                break;
        }
    }

    public static void exercice1() 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("N ?");
        int N = sc.nextInt();
        int somme = 0, nombre = 0;
        for (int i = 1; i <= N; i++) {
            System.out.println("nombre " + i + " ? ");
            nombre = sc.nextInt();
            somme += nombre;
            System.out.println("Resultat intermédiaire : " + somme);
        }
        System.out.println("\nResultat Final : " + somme);

    }

    public static void exercice2() 
    {
        Scanner sc = new Scanner(System.in);
        int somme = 0, nombre = 0;
        while (nombre >= 0) {
            System.out.println("nombre " + " ? ");
            nombre = sc.nextInt();
            if (nombre >= 0)
                somme += nombre;

            System.out.println("\nResultat Final : " + somme);
        }
    }

    public static void exercice3() 
    {
        System.out.println("N ?");
        int N = sc.nextInt();
        int f = 1;
        for (int i = 1; i <= N; i++) {
            System.out.println("ancien f :" + f);
            f = f * i; // f *= i;
            System.out.println("nouveau f :" + f);

        }
    }

    public static void exercice4() 
    {
        short bin = sc.nextShort();
        for (int i = 0; i <= 4; i++) {
        while (bin != 0)
        {
            long digit = bin % 10;
            long n10 = n10 + digit * Math.pow(2,i);
        }
    }
}
