/**
 * Classe "Score" pour gérer le score du joueur
 */
class Score {

    // Variable pour stocker le score actuel du joueur
    private int score;
    
    // Constructeur de la classe: initialise le score à 0
    public Score() {
        this.score = 0;
    }
    
    /** Méthode "ajouterPoints", calcule les points à ajouter au score en fonction du coup effectué
     *  La formule utilisée est : (n - 2)², uniquement si n ≥ 2
     *  Cela encourage à supprimer de grands groupes de blocs
     */
    public void ajouterPoints(int n) {
        if (n >= 2) {
            score += (n - 2) * (n - 2);
        }
    }
    
    // Méthode "getScore" pour renvoyer le score actuel du joueur
    public int getScore() {
        return score;
    }
}