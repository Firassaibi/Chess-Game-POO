package modele.plateau;

import modele.jeu.piece.Piece;


public class Case
{
    protected Piece piece;
    protected Plateau plateau;


    public Case(Plateau plateau)
    {
        this.plateau = plateau;
    }

    public void quitterLaCase()
    {
        this.piece = null;
    }

    public void arriverDansLaCase(Piece piece)
    {
        this.piece = piece;
    }

    public Piece getPiece()
    {
        return piece;
    }

    public boolean estVide()
    {
         return piece == null;
    }
}
