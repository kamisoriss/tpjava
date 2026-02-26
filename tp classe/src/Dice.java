import java.util.Random;

//1. créer la classe
public class Dice
{
    //2.Définir les attributs
    private int nombre_face;
    private String forme;
    private String representation_chiffre;
    private String couleurDe;
    private String couleurpoint;
    private String oppaciter;
    public Dice()    
    {
       this.nombre_face = 6;
       this.forme = "carrer";
       this.representation_chiffre = "point";
       this.couleurDe="blanc";
       this.couleurpoint="noir";
       this.oppaciter="plein"; 
    }
    public Dice(int nombre_face)
    {
        if (nombre_face >6 && nombre_face < 50) 
            {
                this.nombre_face = nombre_face;
                this.forme = "hexagone";
                this.representation_chiffre = "chiffre";
                this.oppaciter = "plein";  
            }
            else if (nombre_face >= 50) 
                {
                    this.nombre_face = nombre_face;
                    this.forme = "sphere";
                    this.representation_chiffre = "chiffre";
                    this.oppaciter = "plein";
                }
        if (nombre_face > 500 || nombre_face <= 300 && nombre_face >= 399 ) {}
        if(nombre_face<6)
        {
            this.nombre_face = nombre_face;
            if (nombre_face>3) 
                {
                    this.forme = "triangulaire";
                    this.oppaciter = "plein";
                }

        }
        if (nombre_face <3 || nombre_face == 40) {}
    }
    @Override
    public String toString() {
        return "Dice [nombre_face=" + nombre_face + ", forme=" + forme + ", representation_chiffre="
                + representation_chiffre + ", couleurDe=" + couleurDe + ", couleurpoint=" + couleurpoint
                + ", oppaciter=" + oppaciter + "]";
    }

    

}
