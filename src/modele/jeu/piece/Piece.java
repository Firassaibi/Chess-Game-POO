package modele.jeu.piece;

import java.util.ArrayList;

import modele.plateau.Case;
import modele.plateau.Plateau;
import modele.plateau.decorateur.DecorateurCasesAccessibles;


public abstract class Piece
{
    protected Couleur couleur;
    protected Case maCase;
    protected Plateau plateau;
    protected DecorateurCasesAccessibles decorateur;
    protected boolean aDejaBouge;

    public Piece(Plateau plateau, Couleur couleur)
    {
        this.plateau = plateau;
        this.couleur = couleur;
        this.couleur = couleur;
        this.aDejaBouge = false;
    }

    public void quitterCase()
    {
        this.maCase.quitterLaCase();
    }

    public void allerSurCase(Case caseArriver)
    {
        if (this.maCase != null)
        {
            quitterCase();
            this.aDejaBouge = true;
        }

        this.maCase = caseArriver;
        this.maCase.arriverDansLaCase(this);
    }

    public Case getCase()
    {
        return this.maCase;
    }

    public Couleur getCouleur()
    {
        return this.couleur;
    }

    /**
     * Indique si la pièce a déjà été déplacée depuis le début de la partie.
     * 
     * @returns {@code true} si la pièce a déjà bougé au moins une fois,
     *          {@code false} si elle est toujours sur sa position initiale.
     */
    public boolean aDejaBouge()
    {
        return this.aDejaBouge;
    }

    public ArrayList<Case> getToutesLesCasesAccessibles()
    {
        return decorateur.getToutesLesCasesAccessibles();
    }
}
