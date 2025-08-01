package modele.plateau.decorateur;

import java.awt.Point;
import java.util.ArrayList;

import modele.jeu.piece.Couleur;
import modele.jeu.piece.Piece;
import modele.plateau.Case;
import modele.plateau.Plateau;

public class DecorateurCavalier extends DecorateurCasesAccessibles
{
    public DecorateurCavalier(DecorateurCasesAccessibles decorateurBase, Plateau plateau, Piece piece)
    {
        super(decorateurBase, plateau, piece);
    }

    @Override
    protected ArrayList<Case> getMesCasesAccessibles()
    {
        ArrayList<Case> mesCases = new ArrayList<>();
        Point positionActuelle = this.plateau.getPoint(this.piece.getCase());
        Couleur PieceQuiJoue = this.piece.getCouleur();

        if (positionActuelle == null) return mesCases;

        Point[] mouvements = {
            new Point(2, 1) ,
            new Point(2 ,-1) ,
            new Point(-2,1),
            new Point(-2,-1),
            new Point(1,2),
            new Point(1,-2),
            new Point(-1,2),
            new Point(-1,-2)
        };

        int x = positionActuelle.x;
        int y = positionActuelle.y;

        // Ajoute les cases en diagonale
        for(int k = 0 ; k < 8 ; k++) 
        {
             int i = x + mouvements[k].x;
             int j = y + mouvements[k].y;
        

                if (plateau.contenuDansGrille(i, j))
                {
                    Case caseActuelle = plateau.getCases()[i][j];

                    if (caseActuelle.getPiece() == null)
                    {
                        mesCases.add(caseActuelle);
                    }
                    else
                    {
                        if (caseActuelle.getPiece().getCouleur() != PieceQuiJoue)
                        {
                            mesCases.add(caseActuelle);
                        }
                        
                    }
                    
                }
            }
        

        return mesCases;
    }
}
