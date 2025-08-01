package modele.jeu.piece;

import modele.plateau.Plateau;
import modele.plateau.decorateur.DecorateurPion;

public class Pion extends Piece
{
    public Pion(Plateau plateau, Couleur couleur)
    {
        super(plateau, couleur);
        this.decorateur = new DecorateurPion(null, plateau, this);
    }
}
