import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

/**
 * Classe principale contenant le main pour lancer le jeu SameGame
 */
public class SameGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { // Utilise le thread de l'interface graphique pour lancer le menu principal
            MenuPrincipal menu = new MenuPrincipal(); // Créer une instance pour le menu
            menu.setVisible(true);// Affiche la fenêtre du menu principal
        });
    }
}