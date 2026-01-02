# Fichier Makefile permettant la compilation propre du programme

# Nom du fichier principal (avec la méthode main)
MAIN = SameGame

# Fichiers source Java
JAVASOURCES = Bloc.java MeilleurScore.java Score.java MenuPrincipal.java Grille.java VueSameGame.java SameGame.java

# Fichiers .class générés après compilation
CLASSES = $(JAVASOURCES:.java=.class)

# Règle principale
all: $(CLASSES)

# Compilation des fichiers .java avec l’option -implicit:none
$(CLASSES): $(JAVASOURCES)
	javac -implicit:none $(JAVASOURCES)

# Exécution du programme
run: all
	java $(MAIN)

# Nettoyage
clean:
	rm -f *.class

mrproper: clean

.PHONY: all run clean mrproper