import java.io.*;
/**
 * La Classe "MeilleurScore" permet de gérer la lecture et l'écriture du meilleur score 
 * dans un fichier
 */

public class MeilleurScore {

    // Fichier pour stocker le meilleur score
    private static final String FICHIER_SCORE = "meilleur_score.txt";

    // Variable pour garder le meilleur score actuel
    private int scoreMax;

    /** Le Constructeur de la classe, initialise le score maximal en le chargeant depuis
     *  le fichier
     */
    public MeilleurScore() {
        scoreMax = chargerMeilleurScore();
    }

    // Méthode "chargerMeilleurScore" permet de charger le meilleur score depuis un fichier
    private int chargerMeilleurScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FICHIER_SCORE))) {
            String ligne = reader.readLine();
            if (ligne != null) {
                return Integer.parseInt(ligne); // Convertit la ligne du fichier en un entier
            }
        } catch (IOException | NumberFormatException e) {
            // Si le fichier n'existe pas ou est corrompu, on retourne 0
            return 0;
        }
        return 0; // On retourne 0 si rien n'est lu
    }

    /** Méthode "sauvegarderMeilleurScore" permet de sauvegarder un nouveau score, 
     *  si celui passé en paramètre est plus élevé que celui se trouvant dans le fichier
     */
    public void sauvegarderMeilleurScore(int score) {
        if (score > scoreMax) {
            scoreMax = score; // Met à jour le score
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FICHIER_SCORE))) {
                writer.write(String.valueOf(scoreMax));
            } catch (IOException e) {
                e.printStackTrace(); // Affiche une erreur si l'écriture échoue
            }
        }
    }

    // Méthode "getMeilleurScore" permet d'obtenir le meilleur score enregistré
    public int getMeilleurScore() {
        return scoreMax;
    }
}
