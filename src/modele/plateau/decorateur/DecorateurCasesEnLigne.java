package modele.plateau.decorateur;

import java.awt.Point;
import java.util.ArrayList;

import modele.jeu.piece.Couleur;
import modele.jeu.piece.Piece;
import modele.plateau.Case;
import modele.plateau.Plateau;


public class DecorateurCasesEnLigne extends DecorateurCasesAccessibles
{
    public DecorateurCasesEnLigne(DecorateurCasesAccessibles decorateurBase, Plateau plateau, Piece piece)
    {
        super(decorateurBase, plateau, piece);
    }

    @Override
    protected ArrayList<Case> getMesCasesAccessibles()
    {
        Couleur PieceQuiJoue = this.piece.getCouleur();
       


        ArrayList<Case> mesCases = new ArrayList<Case>();
        Point positionActuelle = this.plateau.getPoint(this.piece.getCase());

        if (positionActuelle == null) return mesCases;

        // Déplacements horizontaux (gauche/droite)
        for(int i = positionActuelle.x + 1; i < Plateau.SIZE_X; i++)
        {
            Case caseActuelle = plateau.getCases()[i][positionActuelle.y];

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
        }
        
        for(int i = positionActuelle.x - 1; i >= 0; i--)
        {
            Case caseActuelle = plateau.getCases()[i][positionActuelle.y];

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
        }

        for(int j = positionActuelle.y + 1; j < Plateau.SIZE_Y; j++)
        {
            Case caseActuelle = plateau.getCases()[positionActuelle.x][j];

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
        }

        for(int j = positionActuelle.y - 1; j >= 0; j--)
        {
            Case caseActuelle = plateau.getCases()[positionActuelle.x][j];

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
        }
        return mesCases;
    }
}
