/* Authors : Simeone Stellato and Alpha Louda Baldet
 Date : 21 septembre 2023
 Project : Simulateur de De
*/

import java.util.*;

public class De {
    //Déclaration des variables
    int NB_DEFAUT_FACE = 6;
    int theNbFaces;
    static int nbFaces;
    static int valeur;
    static int VALEUR_MAX_DE = 6;
    static int VALEUR_MIN_DE = 1;

    static int lancerDe1;
    static int lancerDe2;

    //Méthodes Get pour aller chercher l'information du lancer
    public int getLancerDe1(){
        return lancerDe1;
    }

    public int getLancerDe2(){
        return lancerDe1;
    }

    public int getValeur() {
        return valeur;
    }

    public int getNbFaces(){
        return nbFaces;
    }

    //Méthodes Set pour utiliser l'information récolter
    public void setValeur(){
        nbFaces = NB_DEFAUT_FACE;
        valeur = lancerDe1();
    }

    public void setNbFaces(int theNbFaces){
        nbFaces = theNbFaces;
        valeur = lancerDe2();
    }

    //Constructeur qui va rendre le lancer de manière aléatoire
    public static int lancerDe1(){
        valeur = ((int)(Math.random() * 100) % VALEUR_MAX_DE + VALEUR_MIN_DE);
        return valeur;
    }

    public static int lancerDe2(){
        valeur = ((int)(Math.random() * 100) % VALEUR_MAX_DE + VALEUR_MIN_DE);
        return valeur;
    }

    public static void main(String[] args){
        System.out.println("Un de de " + nbFaces + " a pour valeur " + valeur);
    }
}

