package modele.plateau.decorateur;

import java.awt.Point;
import java.util.ArrayList;

import modele.jeu.piece.Piece;
import modele.plateau.Case;
import modele.plateau.Plateau;

public class DecorateurCasesRoi extends DecorateurCasesAccessibles
{
    public DecorateurCasesRoi(DecorateurCasesAccessibles decorateurBase, Plateau plateau, Piece piece)
    {
        super(decorateurBase, plateau, piece);
    }

    @Override
    public ArrayList<Case> getMesCasesAccessibles()
    {
        ArrayList<Case> mesCases = new ArrayList<>();
        Point positionActuelle = this.plateau.getPoint(this.piece.getCase());

        if (positionActuelle == null) return mesCases;

        for (int dx = -1; dx <= 1; dx++)
        {
            for (int dy = -1; dy <= 1; dy++)
            {
                if (dx == 0 && dy == 0) continue;
                int nx = positionActuelle.x + dx;
                int ny = positionActuelle.y + dy;

                if (plateau.contenuDansGrille(nx, ny))
                {
                    Case caseCible = plateau.getCases()[nx][ny];
                    if (caseCible != null) mesCases.add(caseCible);
                }
            }
        }

        return mesCases;
    }
}
