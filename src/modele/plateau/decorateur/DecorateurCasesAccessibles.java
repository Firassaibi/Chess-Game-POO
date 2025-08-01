package modele.plateau.decorateur;

import modele.jeu.piece.Piece;
import modele.plateau.Case;
import modele.plateau.Plateau;

import java.util.ArrayList;


public abstract class DecorateurCasesAccessibles
{
    protected DecorateurCasesAccessibles decorateurBase;
    protected Plateau plateau;
    protected Piece piece;

    
    public DecorateurCasesAccessibles(DecorateurCasesAccessibles decorateurBase, Plateau plateau, Piece piece)
    {
        this.decorateurBase = decorateurBase;
        this.plateau = plateau;
        this.piece = piece;
    }

    public ArrayList<Case> getToutesLesCasesAccessibles()
    {
        ArrayList<Case> casesAccessibles = this.getMesCasesAccessibles();

        if (this.decorateurBase != null)
        {
            casesAccessibles.addAll(this.decorateurBase.getToutesLesCasesAccessibles());
        }

        return casesAccessibles;
    }

    protected abstract ArrayList<Case> getMesCasesAccessibles();
}