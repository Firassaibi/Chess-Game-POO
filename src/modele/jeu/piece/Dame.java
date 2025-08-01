package modele.jeu.piece;

import modele.plateau.Plateau;
import modele.plateau.decorateur.DecorateurCasesEnDiagonale;
import modele.plateau.decorateur.DecorateurCasesEnLigne;


public class Dame extends Piece 
{
    public Dame(Plateau plateau, Couleur couleur)
    {
        super(plateau, couleur);
        this.decorateur = new DecorateurCasesEnLigne(
            new DecorateurCasesEnDiagonale(null, plateau, this),
            plateau,
            this
        );
    }
}

   