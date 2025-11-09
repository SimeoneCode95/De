/* Authors : Simeone Stellato and Alpha Louda Baldet
 Date : 21 septembre 2023
 Project : Simulateur de De
*/

import java.util.Random;
import java.util.Scanner;

public class JeuDe {

    public static void main(String[] args) {
        int utilisateurPoints = 0;
        int ordinateurPoints = 0;
        int joueurActuel = 0;
        int lancer = 0;
        int pointsObtenusDe1 = 0;
        int pointsObtenusDe2 = 0;
        char choix;
        int NB_DEFAUT_FACE = 6;
        int theNbFaces;
        int nbFaces;
        int valeurActuel;
        int VALEUR_MAX_DE = 6; // Corrected the declaration and initialization
        int VALEUR_MIN_DE = 1; // Corrected the declaration and initialization
        int valeurAleatoire;
        int resetPoints;

        Scanner lectureClavier = new Scanner(System.in);
        System.out.println("Dans cette application, tu vas jouer à un jeu de dés contre l'ordinateur.");
        System.out.println("Le but de ce jeu est de se rendre à 100 points avant l'ordinateur");

        Random random = new Random(); // Crée un objet Random pour générer des nombres aléatoires

        while (utilisateurPoints < 100 && ordinateurPoints < 100) {
            System.out.println("Pointage de l'utilisateur : " + utilisateurPoints);
            System.out.println("Pointage de l'ordinateur : " + ordinateurPoints);

            if(joueurActuel == utilisateurPoints) {
                System.out.println("C'est le tour du Joueur ");
            } else if (joueurActuel == ordinateurPoints) {
                System.out.println("C'est le tour de l'Ordinateur ");
            }

            int De1 = De.lancerDe1();
            int De2 = De.lancerDe2();

            System.out.println("Les dés sont lancés...");
            System.out.println("Nombres obtenus sont : " + De1 + " et " + De2);

            // Calcule les points obtenus en fonction de la somme des valeurs des dés
            pointsObtenusDe1 = De1;
            pointsObtenusDe2 = De2;

            switch (pointsObtenusDe1 & pointsObtenusDe2) {
                case 1:
                    System.out.println("Oups, tu n'as pas de chance, tu as perdu");
                    break;
                case 2:
                    System.out.println("Plus 2 points pour le user");
                    break;
                case 3:
                    System.out.println("Plus 3 points pour le user");
                    break;
                case 4:
                    System.out.println("Plus 4 points pour le user");
                    break;
                case 5:
                    System.out.println("Un beau chiffre ça, plus 5 points pour toi!");
                    break;
                case 6:
                    System.out.println("Jackpot! Plus 6 points pour le user!");
                    break;
                default:
                    System.out.println("Aucun point pour ce tour");
                    break;
            }

            if (pointsObtenusDe1 == 1) {
                System.out.println("Oups, tu as obtenu un 1, tu perds ce tour!");
                pointsObtenusDe1 = 0;
                joueurActuel = (joueurActuel + 1) % 2;
            } else if(pointsObtenusDe2 == 1) {
                pointsObtenusDe2 = 0;
                joueurActuel = (joueurActuel + 1) % 2;
            }
            utilisateurPoints += pointsObtenusDe1;
            ordinateurPoints += pointsObtenusDe2;

            System.out.println("Scores finaux :");
            System.out.println("Utilisateur : " + utilisateurPoints);
            System.out.println("Ordinateur : " + ordinateurPoints);

            if (utilisateurPoints >= 100) {
                System.out.println("L'utilisateur a gagné!");
            } else if (ordinateurPoints >= 100) {
                System.out.println("L'ordinateur a gagné!");
            } else {
                System.out.println("Continuons...");
            }

            System.out.println("Voulez-vous relancer les dés? Appuyez sur O pour oui ou N pour arrêter le jeu");
            choix = lectureClavier.next().charAt(0);

            if (choix == 'N' || choix == 'n') {
                break; // Sortir de la boucle de jeu
            }

            // Changer de joueur pour le prochain tour
            joueurActuel = (joueurActuel == 1) ? 2 : 1;
        }

        lectureClavier.close();
    }
}