package romainjava;
public class Fonction 
{
    public static String creePseudo(String prenom,String nom)
    {
        String p = prenom.substring(0,3);
        String n = nom.substring(0,3);
        return p+n;
    }
    public static boolean verifierpassword(String password)
    {
        if (password.isEmpty()) {
            return false;
        }
        return true;
    }
}
