package modele.plateau.decorateur;

import java.awt.Point;
import java.util.ArrayList;

import modele.jeu.Coup;
import modele.jeu.piece.Couleur;
import modele.jeu.piece.Piece;
import modele.jeu.piece.Pion;
import modele.plateau.Case;
import modele.plateau.Plateau;

public class DecorateurPion extends DecorateurCasesAccessibles
{
    public DecorateurPion(DecorateurCasesAccessibles decorateurBase, Plateau plateau, Piece piece)
    {
        super(decorateurBase, plateau, piece);
    }

    @Override
    public ArrayList<Case> getMesCasesAccessibles()
    {
        ArrayList<Case> mesCases = new ArrayList<>();
        Point position = plateau.getPoint(piece.getCase());

        if (position == null) return mesCases;

        int direction = (piece.getCouleur() == Couleur.BLANC) ? 1 : -1;
        int x = position.x;
        int y = position.y;

        // Avance d'une case
        ajouterCaseSiVide(mesCases, x, y + direction);

        // Avance de deux cases si le pion n'a pas encore bougé
        if (!piece.aDejaBouge() && estCaseVide(x, y + direction))
        {
            ajouterCaseSiVide(mesCases, x, y + 2*direction);
        }

        // Captures diagonales
        int[] dx = {-1, 1};
        for (int deltaX : dx)
        {
            int cibleX = x + deltaX;
            int cibleY = y + direction;

            if (plateau.contenuDansGrille(cibleX, cibleY))
            {
                Case caseCible = plateau.getCases()[cibleX][cibleY];
                if (!caseCible.estVide() && caseCible.getPiece().getCouleur() != piece.getCouleur())
                {
                    mesCases.add(caseCible);
                }
            }
            
            /* Prise en passant
            int pionEnnemiY = y; // Même ligne que le pion actuel
            if (plateau.contenuDansGrille(cibleX, pionEnnemiY)) {
                Case casePionEnnemi = plateau.getCases()[cibleX][pionEnnemiY];
                Piece pionEnnemi = casePionEnnemi.getPiece();

                // Vérifie que c'est un pion adverse
                if (pionEnnemi != null && pionEnnemi instanceof Pion
                        && pionEnnemi.getCouleur() != piece.getCouleur()) {

                    Coup dernierCoup = plateau.getDernierCoup();

                    if (dernierCoup != null
                            && dernierCoup.getPiece() == pionEnnemi
                            && Math.abs(dernierCoup.getDepart().getY() - dernierCoup.getArrivee().getY()) == 2
                            && dernierCoup.getArrivee() == casePionEnnemi) {

                        // Prise en passant possible
                        Case casePrise = plateau.getCases()[cibleX][y + direction];
                        mesCases.add(casePrise);
                    }
                }
            }*/
        }

        return mesCases;
    }


    private void ajouterCaseSiVide(ArrayList<Case> cases, int x, int y)
    {
        if (plateau.contenuDansGrille(x, y))
        {
            Case c = plateau.getCases()[x][y];
            if (c.estVide())
            {
                cases.add(c);
            }
        }
    }

    private boolean estCaseVide(int x, int y)
    {
        return plateau.contenuDansGrille(x, y) && plateau.getCases()[x][y].estVide();
    }
}
