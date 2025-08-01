package modele.plateau.decorateur;

import java.awt.Point;
import java.util.ArrayList;

import modele.jeu.piece.Couleur;
import modele.jeu.piece.Piece;
import modele.plateau.Case;
import modele.plateau.Plateau;

public class DecorateurCasesEnDiagonale extends DecorateurCasesAccessibles
{
    public DecorateurCasesEnDiagonale(DecorateurCasesAccessibles decorateurBase, Plateau plateau, Piece piece)
    {
        super(decorateurBase, plateau, piece);
    }

    @Override
    protected ArrayList<Case> getMesCasesAccessibles()
    {
        // Commence par récupérer les cases accessibles déjà définies par le décorateur précédent
        ArrayList<Case> mesCases = new ArrayList<Case>();
        Point positionActuelle = this.plateau.getPoint(this.piece.getCase());
        Couleur PieceQuiJoue = this.piece.getCouleur();


        if (positionActuelle == null) return mesCases;

        int x = positionActuelle.x;
        int y = positionActuelle.y;

        // Ajoute les cases en diagonale
        for (int dx = -1; dx <= 1; dx += 2)
        {
            for (int dy = -1; dy <= 1; dy += 2)
            {
                int i = x + dx;
                int j = y + dy;

                while (plateau.contenuDansGrille(i, j))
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
                        break;
                    }
                    i += dx;
                    j += dy;
                }
            }
        }

        return mesCases;
    }
}
