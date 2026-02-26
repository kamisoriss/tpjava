import java.util.Scanner;

public class App {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        int choix;
        System.out.println("choisir un exercice (1-6)");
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
            case 5:
                System.out.println("vous avez choisi l'option 5");
                exercice5();
                break;
            case 6:
                System.out.println("vous avez choisi l'option 6");
                exercice6();
                break;
            default:
                break;
        }
        
    }

    public static void exercice1() {
        short age;
        age = sc.nextShort();
        if (age >= 18) {
            System.out.println("il faut être mineur");
        }
        sc.close();
    }

    public static void exercice2() {
        System.out.println("exercice 2 A");
        while (true) {
            short heure, minute;
            System.out.println("donner une heure");
            heure = sc.nextShort();
            System.out.println("donner une minute");
            minute = sc.nextShort();
            if (heure >= 24 || heure < 0 || minute <= 1 || minute >= 60) {
                System.out.println("heure doit être entre 0 et 23 et les minute entre 1 et 59");
            } else {
                System.out.println("dans 1min il sera " + heure + "h et " + (minute + 1) + "min");
                break;
            }
        }
        System.out.println("exercice 2 B");
        while (true) {
            short heure, minute, seconde;
            System.out.println("donner une heure");
            heure = sc.nextShort();
            System.out.println("donner une minute");
            minute = sc.nextShort();
            System.out.println("donner une seconde");
            seconde = sc.nextShort();
            if (heure >= 24 || heure < 0 || minute <= 1 || minute >= 60 || seconde <= 1 || seconde >= 60) {
                System.out.println("heure doit être entre 0 et 23 et les minute et seconde entre 1 et 59");
            } else {
                System.out.println("dans 1min il sera " + heure + "h, " + (minute + 1) + "min et " + seconde + "s");
                break;
            }
        }
    }

    public static void exercice3() {
        System.out.println("exercice 3A");
        short j, m, a;
        System.out.println("donner un jour");
        j = sc.nextShort();
        System.out.println("donner un mois");
        m = sc.nextShort();
        System.out.println("donner une année");
        a = sc.nextShort();
        while (true) {
            if (j < 1 || j > 31) {
                System.out.println("jourinvalide un jour doit être entre 1 et 31");
                j = sc.nextShort();
            }
            if (m < 1 || m > 12) {
                System.out.println("moisinvalide un mois doit être entre 1 et 12");
                m = sc.nextShort();
            }
            if (a < 0) {
                System.out.println("anneeinvalide une année doit être positive");
                a = sc.nextShort();
            } else {
                System.out.println("la date est le " + j + "/" + m + "/" + a);
                break;
            }
        }
        System.out.println("exercice 3B");
        while (true) {
            short jb, mb, ab;
            System.out.println("donner un jour");
            jb = sc.nextShort();
            System.out.println("donner un mois");
            mb = sc.nextShort();
            System.out.println("donner une année");
            ab = sc.nextShort();
            if (jb >=1 && jb <= 31){  //test si jb compris entre 1 et 31
                //System.out.println("jourinvalide un jour doit être entre 1 et 31");
                jb = sc.nextShort();
                if (mb == 2 && jb > 28 && ab % 4 == 0) {
                    System.out.println("février ne peut pas avoir plus de 28 jours les année non bixestile");
                    System.out.println("donner un jour valide");
                    jb = sc.nextShort();
                    if (mb == 2 && jb > 29 && ab % 4 != 0) {
                        System.out.println("février ne peut pas avoir plus de 29 jours les année bixestile");
                        System.out.println("donner un jour valide");
                        jb = sc.nextShort();
                    }
                }
                if ((mb == 4 || mb == 6 || mb == 9 || mb == 11) && jb > 30) {
                    System.out.println("ce mois ne peut pas avoir plus de 30 jours");
                    jb = sc.nextShort();
                }
            }
            else {
                System.out.println("jourinvalide un jour doit être entre 1 et 31");
                jb = sc.nextShort();
            }
            if (mb < 1 || mb > 12) {
                System.out.println("moisinvalide un mois doit être entre 1 et 12");
                m = sc.nextShort();
            }
            if (a < 0) {
                System.out.println("anneeinvalide une année doit être positive");
                a = sc.nextShort();
            } else {
                System.out.println("la date est le " + jb + "/" + mb + "/" + ab);
                break;
            }
        }

    }

    public static void exercice4() 
    {
        
    }

    public static void exercice5() {

    }

    public static void exercice6() {

    }
}
