import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

/** La Classe "MenuPrincipal" représente et gère le menu principale du jeu
 */
public class MenuPrincipal extends JFrame {

    // 2 boutons l'un permettant de lancer une partie et l'autre de quitter le jeu
    private JButton boutonLancerPartie;
    private JButton boutonQuitter;

    /** Constructeur de la classe: initialise la fenêtre, les boutons et le fond d'écran
     */ 
    public MenuPrincipal() {
        setTitle("SameGame | Menu Principal");
        setSize(800, 560);  // Taille de la fenetre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); //centre la fenetre sur l'écran
        setLayout(new BorderLayout());

        // Créer les 2 boutons citer plus haut
        boutonLancerPartie = new JButton("Lancer une Partie");
        boutonQuitter = new JButton("Quitter");

        // Ajout des actions associées aux boutons ci-dessus
        boutonLancerPartie.addActionListener(e -> lancerPartie());
        boutonQuitter.addActionListener(e -> System.exit(0));

        // Panneau du bas pour les boutons
        JPanel panelBoutons = new JPanel();
        panelBoutons.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10)); //Alignement centré 
        panelBoutons.setOpaque(false); // Transparence
        panelBoutons.add(boutonLancerPartie);
        panelBoutons.add(boutonQuitter);

        // Panel principal avec image en fond
        try {
            BufferedImage image = ImageIO.read(new File("Fond_SameGame.png")); // Charge l'image de fond choisie
            ImagePanel imagePanel = new ImagePanel(image); // Panneau pour l'image de fond
            imagePanel.setLayout(new BorderLayout());
            imagePanel.add(panelBoutons, BorderLayout.SOUTH); // Ajout des boutons en bas
            setContentPane(imagePanel);
        } catch (Exception e) {
            e.printStackTrace();
            // En cas d'erreur, on montre quand même les boutons sans image
            add(panelBoutons, BorderLayout.SOUTH);
        }
    }

    // Méthode "lancerPartie", permet de fermer le menu principal et d'ouvrir l'écran de jeu
    private void lancerPartie() {
        this.dispose();
        SwingUtilities.invokeLater(() -> {
            VueSameGame vue = new VueSameGame();
            vue.setVisible(true);
        });
    }

    /**
     * Classe interne représentant un panneau avec une image de fond.
     * Permet d'étendre JPanel pour dessiner une image redimensionnée.
     */
    static class ImagePanel extends JPanel {
        private Image image;

        public ImagePanel(Image image) {
            this.image = image;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            // Redimensionner l’image à la taille du panel
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    }
}