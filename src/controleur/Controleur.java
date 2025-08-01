package controleur;

import vue.Vue;
import modele.jeu.Coup;
import modele.jeu.Jeu;
import modele.plateau.Case;
import modele.plateau.Plateau;
import modele.jeu.piece.Piece;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class Controleur {
    private Vue vue;
    private Jeu jeu;
    private Case caseClic1;

    public Controleur(Vue vue, Jeu jeu)
    {
        this.vue = vue;
        this.jeu = jeu;

        for (int y = 0; y < Plateau.SIZE_Y; y++)
        {
            for (int x = 0; x < Plateau.SIZE_X; x++)
            {
                final int xx = x;
                final int yy = y;

                vue.setCaseMouseListener(x, y, new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e)
                    {
                        // Si c'est le premier clic, on sélectionne la pièce
                        if (caseClic1 == null)
                        {
                            caseClic1 = vue.getCase(xx, yy);
                            Piece piece = caseClic1.getPiece();
                            
                            // Si aucune pièce n'est présente sur la case cliquée, on ignore le clic
                            if (piece == null || piece.getCouleur() == jeu.getCouleurJoueurCourant())
                            {
                                caseClic1 = null;
                                return;
                            }
                            

                            // Calculer les cases accessibles de la pièce sélectionnée
                            ArrayList<Case> casesAccessibles = piece.getToutesLesCasesAccessibles();
                            vue.resetCouleursCases();
                            vue.highlightCasesAccessibles(casesAccessibles);
                        }
                        else
                        {
                            Case caseClic2 = vue.getCase(xx, yy);

                            // Vérifier si la case de destination est une case accessible
                            if (caseClic2 != null
                            && caseClic1.getPiece().getToutesLesCasesAccessibles().contains(caseClic2))
                            {
                                // Si la case est valide, on applique le coup
                                jeu.envoyerCoup(new Coup(caseClic1, caseClic2));
                            }

                            // Réinitialiser le premier clic
                            caseClic1 = null;
                            vue.resetCouleursCases();  // Réinitialiser la couleur des cases
                        }
                    }
                });
            }
        }
    }
}
