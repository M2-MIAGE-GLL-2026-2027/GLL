import java.util.Arrays;
import java.util.Scanner;

public class Morpion {

    static String[] echiquier;
    static String symbol;

    static String evalGagnant() {
        for (int i = 0; i < 8; i++) {
            String ligne = null;
            switch (i) {
            case 0:
                ligne = echiquier[0] + echiquier[1] + echiquier[2];break;
            case 1:
                ligne = echiquier[3] + echiquier[4] + echiquier[5];break;
            case 2:
                ligne = echiquier[6] + echiquier[7] + echiquier[8];break;
            case 3:
                ligne = echiquier[0] + echiquier[3] + echiquier[6];break;
            case 4:
                ligne = echiquier[1] + echiquier[4] + echiquier[7];break;
            case 5:
                ligne = echiquier[2] + echiquier[5] + echiquier[8];break;
            case 6:
                ligne = echiquier[0] + echiquier[4] + echiquier[8];break;
            case 7:
                ligne = echiquier[2] + echiquier[4] + echiquier[6];break;
            }
            if (ligne.equals("XXX")) return "X";
            if (ligne.equals("OOO")) return "O";
        }

        for (int i = 0; i < 9; i++) {
            if (Arrays.asList(echiquier).contains(
                    String.valueOf(i + 1)))
                break;
            else if (i == 8)
                return "egalite";
        }

        System.out.println("Tour de " + symbol + "." +
            " Placez " + symbol + " a la case:");
        return null;
    }


    // Affichage de l'echiquier
    /* |---|---|---|
       | 1 | 2 | 3 |
       |-----------|
       | 4 | 5 | 6 |
       |-----------|
       | 7 | 8 | 9 |
       |---|---|---|*/

static void affichEchiquier() {
    System.out.println("|---|---|---|");
    for (int i = 0; i < 9; i += 3) {
        System.out.println("| " + echiquier[i] + " | " + echiquier[i + 1] + " | " + echiquier[i + 2] + " |");
        if (i < 6) {
            System.out.println("|-----------|");
        }
    }
    System.out.println("|---|---|---|");
}

    static String choisirPremierJoueur(Scanner in) {
        while (true) {
            System.out.print("Choisir le premier joueur (C) ou tirer au sort (R) ? ");
            String mode = in.nextLine().trim().toUpperCase();

            if (mode.equals("R")) {
                System.out.println("Tirage au sort du joueur qui commence...");
                return new Random().nextBoolean() ? "X" : "O";
            }

            if (mode.equals("C")) {
                while (true) {
                    System.out.print("Quel joueur commence (X ou O) ? ");
                    String choix = in.nextLine().trim().toUpperCase();
                    if (choix.equals("X") || choix.equals("O"))
                        return choix;
                    System.out.println("Choix invalide. Veuillez saisir X ou O.");
                }
            }

            System.out.println("Choix invalide. Veuillez saisir C ou R.");
        }
    }

    static boolean choisirModeJeu(Scanner in) {
        while (true) {
            System.out.println("Choisissez le mode de jeu :");
            System.out.println("1. Joueur contre Joueur");
            System.out.println("2. Joueur contre Ordinateur");
            System.out.print("Votre choix (1 ou 2) : ");
            String choix = in.next().trim();
            if (choix.equals("1")) return false;
            if (choix.equals("2")) return true;
            System.out.println("Choix invalide. Veuillez entrer 1 ou 2.");
        }
    }

    static String choisirSymbole(Scanner in) {
        while (true) {
            System.out.print("Choisissez votre symbole (X ou O) : ");
            String choix = in.next().trim().toUpperCase();
            if (choix.equals("X") || choix.equals("O")) {
                return choix;
            }
            System.out.println("Choix invalide. Veuillez saisir X ou O.");
        }
    }

    static int coupOrdinateur() {
        List<Integer> casesLibres = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            if (echiquier[i].equals(String.valueOf(i + 1))) {
                casesLibres.add(i + 1);
            }
        }

        int[][] alignements = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };
        String autreSymbole = symbol.equals("X") ? "O" : "X";
        for (String symboleCible : new String[] {symbol, autreSymbole}) {
            for (int[] alignement : alignements) {
                int nbSymboles = 0;
                int caseLibre = -1;
                for (int index : alignement) {
                    if (echiquier[index].equals(symboleCible)) {
                        nbSymboles++;
                    } else if (casesLibres.contains(index + 1)) {
                        caseLibre = index;
                    }
                }
                if (nbSymboles == 2 && caseLibre != -1) {
                    return caseLibre + 1;
                }
            }
        }

        Random rand = new Random();
        return casesLibres.get(rand.nextInt(casesLibres.size()));
    }

    static int nbCoups;
    static boolean abandon;

    // ===== Bilan de la session =====
    static int nbParties = 0;
    static int victoiresX = 0;
    static int victoiresO = 0;
    static int nbEgalites = 0;
    static int totalCoups = 0;

    // Enregistre le resultat d'une partie terminee
    static void enregistrerPartie(String winner) {
        nbParties++;
        totalCoups += nbCoups;
        if (winner.equals("X")) victoiresX++;
        else if (winner.equals("O")) victoiresO++;
        else if (winner.equals("egalite")) nbEgalites++;
    }

    // Texte du bilan (utilise par la console et par l'interface graphique)
    static String texteBilan() {
        return "Parties jouees       : " + nbParties + "\n"
             + "Victoires joueur X   : " + victoiresX + "\n"
             + "Victoires joueur O   : " + victoiresO + "\n"
             + "Egalites             : " + nbEgalites + "\n"
             + "Total de coups joues : " + totalCoups;
    }

    // Affiche le bilan complet de la session dans la console
    static void afficherBilan() {
        System.out.println();
        System.out.println("========== BILAN DE LA SESSION ==========");
        System.out.println(texteBilan());
        System.out.println("=========================================");
    }

    static String jouerPartie(Scanner in) {
        String winner = null;
        nbCoups = 0;
        abandon = false;
        echiquier = new String[9];

        for (int i = 0; i < 9; i++)
            echiquier[i] = String.valueOf(i + 1);

        System.out.println("Bienvenu au morpion.");
        symbol = choisirPremierJoueur(in);
        System.out.println("Le joueur " + symbol + " commence.");
        boolean contreOrdi = choisirModeJeu(in);
        String symboleOrdi = null;
        if (contreOrdi) {
            String symboleHumain = choisirSymbole(in);
            symboleOrdi = symboleHumain.equals("X") ? "O" : "X";
        }
        in.nextLine();
        System.out.println("(Tapez Q pendant votre tour pour abandonner)");

        affichEchiquier();
        System.out.println("Joueur " + symbol + " commence."
            + " Placez " + symbol + " a la case:");

        while (winner == null) {
            int chiffre;

            if (contreOrdi && symbol.equals(symboleOrdi)) {
                chiffre = coupOrdinateur();
                System.out.println("L'ordinateur (" + symbol + ") joue en case " + chiffre);
            } else {
                String saisie = in.nextLine().trim();

                if (saisie.equalsIgnoreCase("Q")) {
                    System.out.println("Le joueur " + symbol + " abandonne la partie.");
                    winner = symbol.equals("X") ? "O" : "X";
                    abandon = true;
                    break;
                }

                try {
                    chiffre = Integer.parseInt(saisie);
                } catch (NumberFormatException e) {
                    System.out.println("Veuillez entrer un chiffre entre 1 et 9.");
                    continue;
                }

                if (chiffre < 1 || chiffre > 9) {
                    System.out.println("Veuillez entrer un chiffre entre 1 et 9.");
                    continue;
                }
            }

            if (echiquier[chiffre - 1].equals(String.valueOf(chiffre))) {
                echiquier[chiffre - 1] = symbol;
                nbCoups++;
                symbol = symbol.equals("X") ? "O" : "X";
                affichEchiquier();
                winner = evalGagnant();
            }
            else
                System.out.println("Case deja prise, entrez un autre chiffre");
        }
        return winner;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Bienvenu au morpion.");

        boolean rejouer;
        do {
            String winner = jouerPartie(in);
            enregistrerPartie(winner);

            if (winner.equals("egalite"))
                System.out.println("Egalite en " + nbCoups + " coups !");
            else if (abandon)
                System.out.println("Victoire de " + winner + " par abandon apres " + nbCoups + " coups.");
            else
                System.out.println("Bravo a " + winner + " ! Victoire en " + nbCoups + " coups.");

            String reponse;
            do {
                System.out.println("Voulez-vous rejouer ? (o/n)");
                reponse = in.nextLine().trim().toLowerCase();

                if (!reponse.equals("o") && !reponse.equals("oui")
                        && !reponse.equals("n") && !reponse.equals("non")) {
                    System.out.println("Reponse invalide. Entrez o ou n.");
                }
            } while (!reponse.equals("o") && !reponse.equals("oui")
                    && !reponse.equals("n") && !reponse.equals("non"));

            rejouer = reponse.equals("o") || reponse.equals("oui");
        } while (rejouer);

        afficherBilan();
        System.out.println("Merci d'avoir joue. A bientot !");
        in.close();
    }
}