public class App 
{
    public static void main(String[] args) throws Exception 
    {
        interval_min_max_nombre(100,20);
    }
    public static String fct_1(int a, String b)   //signature: (int, String) -> String
    {
        return "string"+ a+"string"+b;
    }
    public static void fct_2 ( int a, int b)
    {
    }
    public static int fct_3 (int a)
    {
        return a;
    }
    public static String fct_4(int a)
    {
        return "caratère";
    }
    public static void fct_5 (int a, String b)
    {

    }
    public static void fct_6 (String a,int b)
    {

    }
    //exercice 2.
    public static int mindeuxnombre (int a, int b)
    {
        return Math.min(a, b);
    }
    public static void interval_min_max_nombre (int a, int b)
    {
        
        int c = 10;
        if (c >Math.min(a,b) && c < Math.max(a, b))
        {System.out.println("ce nombre est compris entre"+ Math.min(a, b)+"et"+ Math.max(a, b));}
        else{System.out.println("ce nombre est pas compris entre"+ Math.min(a, b)+"et"+ Math.max(a, b));}
    }
}
