package modele.jeu.piece;

import modele.plateau.Plateau;
import modele.plateau.decorateur.DecorateurCavalier;


public class Cavalier extends Piece
{
    public Cavalier(Plateau plateau, Couleur couleur)
    {
        super(plateau, couleur);///constructeur de piece
        this.decorateur = new DecorateurCavalier( null, plateau, this);
    }
}
