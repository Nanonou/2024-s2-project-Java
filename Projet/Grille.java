import java.io.*;
import java.util.*;
import java.awt.Point;
/**
 * Classe représentant la grille du jeu
 * Elle gère la génération, l'affichage et la manipulation des blocs dans la grille
*/


class Grille {
    public static final int COLONNES = 15; // Nombre de colonnes dans la grille
    public static final int LIGNES = 10;   // Nombre de lignes dans la grille
    private Bloc[][] grille;             // Tableau 2D représentant la grille

// Constructeur de la classe, remplit la grille aléatoirement
    public Grille() {
        grille = new Bloc[LIGNES][COLONNES];
        remplirAleatoirement();
    }

// Constructeur qui charge une grille à partir d’un fichier 
    public Grille(File fichier) throws IOException {
        grille = new Bloc[LIGNES][COLONNES];
        chargerDepuisFichier(fichier);
    }

/**
* Méthode "chargerDepuisFichier", charge la grille depuis un fichier texte
* Chaque caractère représente un bloc : 'R' = Rouge, 'V' = Vert, 'B' = Bleu.
*/
    private void chargerDepuisFichier(File fichier) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(fichier));
        String ligne;
        int i = 0;
        while ((ligne = br.readLine()) != null && i < LIGNES) {
            for (int j = 0; j < Math.min(ligne.length(), COLONNES); j++) {
                char c = ligne.charAt(j);
                switch (c) {
                    case 'R':
                        grille[i][j] = new Bloc(Bloc.Couleur.ROUGE); break;
                    case 'V':
                        grille[i][j] = new Bloc(Bloc.Couleur.VERT); break;
                    case 'B':
                        grille[i][j] = new Bloc(Bloc.Couleur.BLEU); break;
                    default:
                        grille[i][j] = null; // Aucun bloc ou caractère invalide
                }
            }
            i++;
        }
        br.close();
    }
    
    /**
     * Méthode "remplirAleatoirement", remplit la grille avec des blocs de couleurs aléatoires.
     */
    private void remplirAleatoirement() {
        Random rand = new Random();
        Bloc.Couleur[] couleurs = Bloc.Couleur.values();
        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j < COLONNES; j++) {
                grille[i][j] = new Bloc(couleurs[rand.nextInt(couleurs.length)]);
            }
        }
    }
    
    // Méthode "getGrille" pour retourner la grille complète
    public Bloc[][] getGrille() {
        return grille;
    }

    
/**
* Méthode "supprimerGroupe", supprime un groupe de blocs adjacents de même couleur à partir d'une position (x, y)
* Retourne la taille du groupe supprimé
*/
    public int supprimerGroupe(int x, int y) {
        Bloc cible = grille[x][y];
        if (cible == null) return 0;
        List<Point> groupe = new ArrayList<>();
        trouverGroupe(x, y, cible.getCouleur(), groupe);
        // Ici, supprime les blocs du groupe
        if (groupe.size() > 1) {
            for (Point p : groupe) {
                grille[p.x][p.y] = null;
            }
            faireTomber(); // Fait tomber les blocs vers le bas
            decalageColonnes(); // Décale les blocs vers la gauche
            return groupe.size(); // Retourne le nombre de blocs supprimés
        }
        return 0;
    }
    
    /**
     * Méthode "aDesCoupsPossibles" vérifie s’il existe encore des coups possibles (groupes de 2 blocs ou plus)
     */
    public boolean aDesCoupsPossibles() {
        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j < COLONNES; j++) {
                if (grille[i][j] != null) {
                    List<Point> groupe = new ArrayList<>();
                    trouverGroupe(i, j, grille[i][j].getCouleur(), groupe);
                    if (groupe.size() > 1) {
                        return true; // Il reste au moins un groupe à supprimer
                    }
                }
            }
        }
        return false;
    }


    /**
     * Méthode "trouverGroupe", trouve un groupe en regardant tous les blocs connectés de même couleur
     */
    public void trouverGroupe(int x, int y, Bloc.Couleur couleur, List<Point> groupe) {

        // Vérifie la couleur et si le bloc a déjà été visité
        if (x < 0 || x >= LIGNES || y < 0 || y >= COLONNES || grille[x][y] == null || grille[x][y].getCouleur() != couleur || groupe.contains(new Point(x, y))) {
            return;
        }

        // Ajoute la position au groupe
        groupe.add(new Point(x, y));

        // Explore les groupes voisins
        trouverGroupe(x + 1, y, couleur, groupe);
        trouverGroupe(x - 1, y, couleur, groupe);
        trouverGroupe(x, y + 1, couleur, groupe);
        trouverGroupe(x, y - 1, couleur, groupe);
    }
    
    /**
     * Méthode "faireTomber" applique la gravité, les blocs tombent vers le bas s’il y a des cases vides en dessous
     */
    private void faireTomber() {
        for (int j = 0; j < COLONNES; j++) {
            int vide = LIGNES - 1;
            for (int i = LIGNES - 1; i >= 0; i--) {
                if (grille[i][j] != null) {
                    grille[vide][j] = grille[i][j];
                    if (i != vide) grille[i][j] = null;
                    vide--;
                }
            }
        }
    }
    

    /**
     * Méthode "decalageColonnes", décale les colonnes vers la gauche si des colonnes sont vides
     */
    private void decalageColonnes() {
        int ecrire = 0; // Position de la prochaine colonne non vide à écrire
        for (int lire = 0; lire < COLONNES; lire++) {
            boolean colonneVide = true;

            // Vérifie si la colonne est vide
            for (int i = 0; i < LIGNES; i++) {
                if (grille[i][lire] != null) {
                    colonneVide = false;
                    break;
                }
            }

            // Si non vide, copie la colonne à la position "ecrire"
            if (!colonneVide) {
                if (lire != ecrire) {
                    for (int i = 0; i < LIGNES; i++) {
                        grille[i][ecrire] = grille[i][lire];
                        grille[i][lire] = null;
                    }
                }
                ecrire++;
            }
        }
    }
}