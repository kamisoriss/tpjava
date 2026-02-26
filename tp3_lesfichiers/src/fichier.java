import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class fichier 
{
   public static void main(String[] args) throws Exception 
   {
    Scanner sc = new Scanner(System.in);
    System.out.println("choix de exercice(1,2,3): ");
    int choix = sc.nextInt();
    switch (choix) {
        case 1:
            exercice1();
        case 2:
            exercice2();
        case 3:
            exercice3();
    }
   }
   public static void exercice1()
   {
    ArrayList<String> maListeDeMot = new ArrayList<>();
    FileReader fr;
    try {
        fr = new FileReader("H:\\tp_java\\tp3_lesfichiers\\src\\fichier\\exo1.txt");
        BufferedReader br=new BufferedReader(fr);
        String word,ligne;
        int cptMOT=0;
        ligne = br.readLine();
        while (ligne != null ) {
             String[] words = ligne.split(" ");

             for (int i = 0; i < words.length; i++) {
                System.out.println( "-"+words[i]);
             }
             ligne = br.readLine();
        }
       
        System.out.println("Nombre de mot du fichier " + cptMOT  
        + " le mot est " + maListeDeMot.get(10000));
    }
    catch (Exception e)
    {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
}
   public static void exercice2()
   {

   }
   public static void exercice3()
   {

   }
}
