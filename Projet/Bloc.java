/**
 * La classe "Bloc" permet de représenter un bloc dans la grille.
 */
class Bloc {

    // Couleur possible pour chaque blocs et attribue de la classe permettant de la sotcker
    enum Couleur { ROUGE, VERT, BLEU }
    private Couleur couleur;

    // Constructeur de la classe "Bloc", initialise un bloc avec une couleur
    public Bloc(Couleur couleur) {
        this.couleur = couleur;
    }
    
    // Méthode "getCouleur" qui renvoie la couleur du bloc 
    public Couleur getCouleur() {
        return couleur;
    }
}