public class exercice8
 {

    /*
    VAR a,b,c,d,e : entier
      DEBUT
      a<-- 40
      b <-- 140
      c<--150
      d<--a
      e<--c
      f<--b
      b<--a
      a<--c
      c<--b
      FIN 
     */
      public static void main(String[] args)
      {
        int a,b,c,d,e,f;
        a = 40;
        b = 140;
        c=150;
        d=a;
        e=c;
        f=b;
        b=d;
        a=e;
        c=f;
        System.out.println(a +" " +b +" "+ c);

      }
 }
