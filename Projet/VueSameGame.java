import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import java.awt.Point;
import java.io.*;


/**
 * Classe représentant la fenêtre graphique du jeu SameGame
 */
public class VueSameGame extends JFrame {
    private Grille grille; // La grille de jeu
    private Score score; // Le score courant
    private int meilleurScore; // Le meilleur score enregistré
    private JLabel scoreLabel; // Affichage du score courant
    private JLabel meilleurScoreLabel; // Affichage du meilleur score
    private JPanel panelJeu; // Panneau principal contenant les boutons/blocs
    private final String SCORE_FILE = "meilleur_score.txt"; // Fichier de sauvegarde du meilleur score
    private boolean partieTerminee = false; // Indique si la partie est finie

// Constructeur de la classe 
    public VueSameGame() {

        // Paramètres de base de la fenêtre
        setTitle("SameGame");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centre la fenêtre
 
        chargerMeilleurScore(); // Charge le meilleur score depuis le fichier
        choisirGrille(); // Demande à l'utilisateur de choisir comment créer la grille

        score = new Score(); // Initialisation du score
        scoreLabel = new JLabel("Score: 0");
        meilleurScoreLabel = new JLabel("Meilleur: " + meilleurScore);

        // Style des labels
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        meilleurScoreLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // Panneau du haut avec le score
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(scoreLabel);
        topPanel.add(Box.createHorizontalStrut(30));
        topPanel.add(meilleurScoreLabel);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);

        // Création du panneau de jeu
        panelJeu = new JPanel(new GridLayout(Grille.LIGNES, Grille.COLONNES));
        rafraichirAffichage();
        add(panelJeu, BorderLayout.CENTER);
    }


    /**
     * Méthode "chargerMeilleurScore", lit le meilleur score enregistré depuis un fichier texte
     */
    private void chargerMeilleurScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SCORE_FILE))) {
            String line = reader.readLine();
            meilleurScore = (line != null) ? Integer.parseInt(line) : 0;
        } catch (IOException | NumberFormatException e) {
            meilleurScore = 0;
        }
    }

    /**
     * Méthode "sauvegarderMeilleurScore", sauvegarde le meilleur score actuel dans un fichier texte.
     */
    private void sauvegarderMeilleurScore() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SCORE_FILE))) {
            writer.write(String.valueOf(meilleurScore));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Méthode "choisirGrille", demande à l'utilisateur comment il veut créer la grille (aléatoire ou depuis un fichier)
     */
    private void choisirGrille() {
        String[] options = {"Grille aléatoire", "Charger depuis un fichier"};
        UIManager.put("OptionPane.minimumSize", new Dimension(400, 150));
        ImageIcon icone = new ImageIcon("Icone_SameGame.png"); // ton image
        int choix = JOptionPane.showOptionDialog(
                this,
                "Choisissez le mode de création de la grille :",
                "Choix de la grille",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                icone,
                options,
                options[0]
        );

        // L'utilisateur choisit de charger une grille depuis un fichier
        if (choix == 1) {
            JFileChooser fileChooser = new JFileChooser();
            int retour = fileChooser.showOpenDialog(this);
            if (retour == JFileChooser.APPROVE_OPTION) {
                File fichier = fileChooser.getSelectedFile();
                try {
                    grille = new Grille(fichier);
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(this, "Erreur lors du chargement du fichier : " + e.getMessage(),
                            "Erreur", JOptionPane.ERROR_MESSAGE);
                    grille = new Grille(); // En cas d'erreur, on crée une grille aléatoire
                }
            } else { 
                grille = new Grille(); // Si aucun fichier n’est sélectionné
            }
        } else {
            grille = new Grille(); // Grille aléatoire par défaut
        }
    }

    /**
     * Méthode "rafraichirAffichage", met à jour l'affichage graphique de la grille.
     */
    private void rafraichirAffichage() {
    if (partieTerminee) {
        // Ne pas rafraîchir l'affichage si la partie est terminée
        return;
    }

    panelJeu.removeAll(); // Vide l'ancien affichage

    for (int i = 0; i < Grille.LIGNES; i++) {
        for (int j = 0; j < Grille.COLONNES; j++) {
            JButton bouton = new JButton();
            Bloc bloc = grille.getGrille()[i][j];
            if (bloc != null) {
                bouton.setBackground(getCouleur(bloc.getCouleur()));
                bouton.setOpaque(true);
                bouton.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
                bouton.setText(getSymbole(bloc.getCouleur()));
                bouton.setFont(new Font("SansSerif", Font.BOLD, 16));
                bouton.setForeground(Color.WHITE);

                int finalI = i, finalJ = j;
                bouton.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        List<Point> groupe = new ArrayList<>();
                        grille.trouverGroupe(finalI, finalJ, bloc.getCouleur(), groupe);
                        if (groupe.size() > 1) {
                            for (Point p : groupe) {
                                JButton boutonGroupe = (JButton) panelJeu.getComponent(p.x * Grille.COLONNES + p.y);
                                boutonGroupe.setBorder(BorderFactory.createRaisedBevelBorder());  // Effet de surélévation
                                boutonGroupe.setBackground(boutonGroupe.getBackground().darker());  // Changer la couleur du fond pour plus de contraste
                            }
                        }
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        rafraichirAffichage(); // Réinitialise l'affichage à la sortie du curseur

                    }
                });

                bouton.addActionListener(e -> {
                    int nbBlocs = grille.supprimerGroupe(finalI, finalJ);
                    score.ajouterPoints(nbBlocs);
                    scoreLabel.setText("Score: " + score.getScore());

                    if (score.getScore() > meilleurScore) {
                        meilleurScore = score.getScore();
                        meilleurScoreLabel.setText("Meilleur Score: " + meilleurScore);
                    }

                    rafraichirAffichage();

                    if (!grille.aDesCoupsPossibles()) {
                        sauvegarderMeilleurScore();
                        partieTerminee = true;
                        afficherEcranFin();  // Affiche la fin de la partie
                    }
                });
            } else {
                bouton.setBackground(Color.WHITE);
                bouton.setEnabled(false); // Case vide : bouton désactivé

            }
            panelJeu.add(bouton);
        }
    }
    panelJeu.revalidate();
    panelJeu.repaint();
}


    /**
     * Méthode "afficherEcranFin", affiche un écran de fin avec le score et des options
     */
private void afficherEcranFin() {
    // Crée un JDialog modal par rapport à la fenêtre de jeu
    JDialog finDialog = new JDialog(this, "Fin de la Partie", true); // true = modal
    finDialog.setSize(400, 200);
    finDialog.setLocationRelativeTo(this); // Centré par rapport à la fenêtre de jeu

    JPanel finPanel = new JPanel();
    finPanel.setLayout(new BoxLayout(finPanel, BoxLayout.Y_AXIS));

    JLabel finLabel = new JLabel("Partie terminée !");
    finLabel.setFont(new Font("Arial", Font.BOLD, 16));
    finLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    finPanel.add(finLabel);

    JLabel scoreLabelFin = new JLabel("Score final: " + score.getScore());
    scoreLabelFin.setFont(new Font("Arial", Font.BOLD, 14));
    scoreLabelFin.setAlignmentX(Component.CENTER_ALIGNMENT);
    finPanel.add(scoreLabelFin);

    JPanel buttonPanel = new JPanel();
    JButton relancerButton = new JButton("Relancer une partie");
    JButton retourMenuButton = new JButton("Retour au menu principal");

    relancerButton.addActionListener(e -> {
        grille = new Grille();
        score = new Score();
        partieTerminee = false;
        rafraichirAffichage(); // Rafraîchit l'écran de jeu
        finDialog.dispose();   // Ferme juste la fenêtre de fin
    });

    retourMenuButton.addActionListener(e -> {
        finDialog.dispose();  // Ferme la fenêtre de fin
        this.dispose();       // Ferme la fenêtre de jeu
        new MenuPrincipal().setVisible(true);
    });

    buttonPanel.add(relancerButton);
    buttonPanel.add(retourMenuButton);

    finPanel.add(Box.createVerticalStrut(10));
    finPanel.add(buttonPanel);
    finDialog.add(finPanel);

    finDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    finDialog.setVisible(true); // Affiche la fenêtre modale (bloque jusqu’à fermeture)
}

    /**
     * Méthode "getSymbole", retourne un symbole pour chaque couleur de bloc
     */
    private String getSymbole(Bloc.Couleur couleur) {
        return switch (couleur) {
            case ROUGE -> "❤";
            case VERT -> "◆";
            case BLEU -> "⬤";
            default -> "";
        };
    }


    /**
     * Méthode "getCouleur", retourne la couleur réelle utilisée pour l'affichage d’un bloc.
     */
    private Color getCouleur(Bloc.Couleur couleur) {
        return switch (couleur) {
            case ROUGE -> new Color(220, 50, 50);
            case VERT -> new Color(30, 180, 90);
            case BLEU -> new Color(50, 100, 220);
            default -> Color.BLACK;
        };
    }
}
