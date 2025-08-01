package modele.jeu.piece;

import modele.plateau.Plateau;
import modele.plateau.decorateur.DecorateurCasesEnDiagonale;


public class Fou extends Piece
{
    public Fou(Plateau plateau, Couleur couleur)
    {
        super(plateau, couleur);
        this.decorateur = new DecorateurCasesEnDiagonale( null, plateau, this);
    }
}
