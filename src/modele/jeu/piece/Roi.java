package modele.jeu.piece;

import modele.plateau.Plateau;
import modele.plateau.decorateur.DecorateurCasesRoi;


public class Roi extends Piece
{
    public Roi(Plateau plateau, Couleur couleur)
    {
        super(plateau, couleur);
        this.decorateur = new DecorateurCasesRoi(null, plateau, this);
    }
}
