package modele.jeu.piece;

import modele.plateau.Plateau;
import modele.plateau.decorateur.DecorateurCasesEnLigne;


public class Tour extends Piece
{
    public Tour(Plateau plateau, Couleur couleur)
    {
        super(plateau, couleur);
        this.decorateur = new DecorateurCasesEnLigne( null, plateau, this);
    }
}
