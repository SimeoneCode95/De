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
        int pointsObtenusDe1 = 0;
        int pointsObtenusDe2 = 0;
        char choix;
        final int NB_DEFAUT_FACE = 6;
        final int VALEUR_MAX_DE = 6;
        final int VALEUR_MIN_DE = 1;
        double valeurAleatoire; // Utilisation de double pour la valeur aléatoire
        final int LANCER_TOUR_MIN = 0;
        final int LANCER_TOUR_MAX = 1;

        Scanner lectureClavier = new Scanner(System.in);
        System.out.println("Bienvenue au jeu de dés! L'objectif est d'atteindre 100 points avant l'ordinateur.");

        Random random = new Random();
        //Debut de la boucle qui évalue les points selon les résultats des dés
        while (utilisateurPoints < 100 && ordinateurPoints < 100) {
            System.out.println("\nPointage - Utilisateur : " + utilisateurPoints + " | Ordinateur : " + ordinateurPoints);
            /*Boucle If qui fait alterner le tour entre l'utilisateur et l'ordinateur*/
            if (joueurActuel == 0) {
                System.out.print("C'est le tour du Joueur ");
            } else if (joueurActuel == 1) {
                System.out.print("C'est le tour de l'Ordinateur ");
            }

            int De1 = random.nextInt(NB_DEFAUT_FACE) + 1;
            int De2 = random.nextInt(NB_DEFAUT_FACE) + 1;

            System.out.println("Les dés sont lancés... Résultats : " + De1 + " et " + De2);
           /*Boucle If qui remet les points a 0 si les deux dés tombent sur 1*/
            if (De1 == 1 && De2 == 1) {
                System.out.println("Double 1 est obtenu, le tour est perdu et le score est remis à 0.");
                pointsObtenusDe1 = 0;
                utilisateurPoints = 0;
                ordinateurPoints = 0;
                joueurActuel = (joueurActuel + 1) % 2;
            } else if (De1 == 1 || De2 == 1) {
                System.out.println("Un 1 est obtenu, le tour est perdu.");
                pointsObtenusDe1 = 0;
                joueurActuel = (joueurActuel + 1) % 2;
            } else {
                pointsObtenusDe1 = De1;
                pointsObtenusDe2 = De2;
               /*Boucle switch qui évalue les points obtenus*/
                switch (pointsObtenusDe1 - pointsObtenusDe2) {
                    case 2:
                    case 3:
                    case 4:
                    case 6:
                        System.out.println("Plus " + (pointsObtenusDe1 - 1) + " points pour le joueur.");
                        System.out.print("Voulez-vous passer la main à l'ordinateur (O/N)? ");
                        choix = lectureClavier.next().charAt(0);
                        if (choix == 'N' || choix == 'n') {
                            joueurActuel = 0;
                        } else {
                            joueurActuel = 1;
                        }
                        break;
                    case 5:
                        System.out.println("Plus 5 points pour l'ordinateur.");
                        valeurAleatoire = random.nextDouble();
                        if (valeurAleatoire >= 0.5) {
                            System.out.println("L'ordinateur continue de jouer.");
                        } else {
                            System.out.println("L'ordinateur passe la main à l'utilisateur.");
                            joueurActuel = 0;
                        }
                        break;
                    default:
                        System.out.println("Aucun point pour ce tour.");
                        joueurActuel = (joueurActuel + 1) % 2;
                        break;
                }
            }

            utilisateurPoints += pointsObtenusDe1;
            ordinateurPoints += pointsObtenusDe2;

            if (utilisateurPoints >= 100) {
                System.out.println("L'utilisateur a gagné!");
            } else if (ordinateurPoints >= 100) {
                System.out.println("L'ordinateur a gagné!");
            }
        }

        lectureClavier.close();
    }
}
//Bienvenue au jeu de dés! L'objectif est d'atteindre 100 points avant l'ordinateur.
//
//Pointage - Utilisateur : 0 | Ordinateur : 0
//C'est le tour du Joueur Les dés sont lancés... Résultats : 6 et 6
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 6 | Ordinateur : 6
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 2 et 4
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 8 | Ordinateur : 10
//C'est le tour du Joueur Les dés sont lancés... Résultats : 6 et 5
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 14 | Ordinateur : 15
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 6 et 5
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 20 | Ordinateur : 20
//C'est le tour du Joueur Les dés sont lancés... Résultats : 2 et 1
//Un 1 est obtenu, le tour est perdu.
//
//Pointage - Utilisateur : 20 | Ordinateur : 25
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 5 et 2
//Plus 4 points pour le joueur.
//Voulez-vous passer la main à l'ordinateur (O/N)? o
//
//Pointage - Utilisateur : 25 | Ordinateur : 27
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 2 et 5
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 27 | Ordinateur : 32
//C'est le tour du Joueur Les dés sont lancés... Résultats : 1 et 1
//Double 1 est obtenu, le tour est perdu et le score est remis à 0.
//
//Pointage - Utilisateur : 0 | Ordinateur : 5
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 1 et 3
//Un 1 est obtenu, le tour est perdu.
//
//Pointage - Utilisateur : 0 | Ordinateur : 10
//C'est le tour du Joueur Les dés sont lancés... Résultats : 6 et 1
//Un 1 est obtenu, le tour est perdu.
//
//Pointage - Utilisateur : 0 | Ordinateur : 15
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 3 et 3
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 3 | Ordinateur : 18
//C'est le tour du Joueur Les dés sont lancés... Résultats : 3 et 2
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 6 | Ordinateur : 20
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 6 et 5
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 12 | Ordinateur : 25
//C'est le tour du Joueur Les dés sont lancés... Résultats : 5 et 5
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 17 | Ordinateur : 30
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 4 et 3
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 21 | Ordinateur : 33
//C'est le tour du Joueur Les dés sont lancés... Résultats : 3 et 1
//Un 1 est obtenu, le tour est perdu.
//
//Pointage - Utilisateur : 21 | Ordinateur : 36
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 5 et 4
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 26 | Ordinateur : 40
//C'est le tour du Joueur Les dés sont lancés... Résultats : 5 et 5
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 31 | Ordinateur : 45
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 4 et 2
//Plus 3 points pour le joueur.
//Voulez-vous passer la main à l'ordinateur (O/N)? n
//
//Pointage - Utilisateur : 35 | Ordinateur : 47
//C'est le tour du Joueur Les dés sont lancés... Résultats : 1 et 4
//Un 1 est obtenu, le tour est perdu.
//
//Pointage - Utilisateur : 35 | Ordinateur : 49
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 2 et 2
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 37 | Ordinateur : 51
//C'est le tour du Joueur Les dés sont lancés... Résultats : 2 et 1
//Un 1 est obtenu, le tour est perdu.
//
//Pointage - Utilisateur : 37 | Ordinateur : 53
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 6 et 5
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 43 | Ordinateur : 58
//C'est le tour du Joueur Les dés sont lancés... Résultats : 3 et 6
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 46 | Ordinateur : 64
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 3 et 5
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 49 | Ordinateur : 69
//C'est le tour du Joueur Les dés sont lancés... Résultats : 4 et 2
//Plus 3 points pour le joueur.
//Voulez-vous passer la main à l'ordinateur (O/N)? n
//
//Pointage - Utilisateur : 53 | Ordinateur : 71
//C'est le tour du Joueur Les dés sont lancés... Résultats : 2 et 2
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 55 | Ordinateur : 73
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 1 et 2
//Un 1 est obtenu, le tour est perdu.
//
//Pointage - Utilisateur : 55 | Ordinateur : 75
//C'est le tour du Joueur Les dés sont lancés... Résultats : 2 et 2
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 57 | Ordinateur : 77
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 2 et 4
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 59 | Ordinateur : 81
//C'est le tour du Joueur Les dés sont lancés... Résultats : 3 et 3
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 62 | Ordinateur : 84
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 5 et 6
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 67 | Ordinateur : 90
//C'est le tour du Joueur Les dés sont lancés... Résultats : 5 et 5
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 72 | Ordinateur : 95
//C'est le tour de l'Ordinateur Les dés sont lancés... Résultats : 5 et 4
//Aucun point pour ce tour.
//
//Pointage - Utilisateur : 77 | Ordinateur : 99
//C'est le tour du Joueur Les dés sont lancés... Résultats : 1 et 4
//Un 1 est obtenu, le tour est perdu.
//L'ordinateur a gagné!


