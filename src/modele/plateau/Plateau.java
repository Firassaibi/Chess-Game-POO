package modele.plateau;

import modele.jeu.piece.*;

import java.awt.Point;
import java.util.HashMap;
import java.util.Observable;


public class Plateau extends Observable
{

    public static final int SIZE_X = 8;
    public static final int SIZE_Y = 8;


    // permet de récupérer la position d'une case à partir de sa référence
    private HashMap<Case, Point> map = new  HashMap<Case, Point>(); // point c'est la position (cordonné) +++ case une piece donnée dans une place quon ne sait pas ds le plateau 
    // permet de récupérer une case à partir de ses coordonnées
    private Case[][] grilleCases = new Case[SIZE_X][SIZE_Y];/// pr obtenir la case 


    public Plateau()
    {
        initPlateauVide();
        placerPieces();
    }

    public Case[][] getCases()
    {
        return grilleCases;
    }

    public Point getPoint(Case maCase)
    {
        return map.get(maCase);
    }

    private void initPlateauVide()
    {
        for (int y = 0; y < Plateau.SIZE_Y; y++)
        {
            for (int x = 0; x < Plateau.SIZE_X; x++)
            {
                grilleCases[x][y] = new Case(this);
                map.put(grilleCases[x][y], new Point(x, y));
            }
        }
    }

    private void placerPieces()
    {
        // Rois
        new Roi(this, Couleur.BLANC).allerSurCase(grilleCases[4][0]);
        new Roi(this, Couleur.NOIR).allerSurCase(grilleCases[4][7]);

        // Dames
        new Dame(this, Couleur.BLANC).allerSurCase(grilleCases[3][0]);
        new Dame(this, Couleur.NOIR).allerSurCase(grilleCases[3][7]);

        // Tours
        new Tour(this, Couleur.BLANC).allerSurCase(grilleCases[0][0]);
        new Tour(this, Couleur.BLANC).allerSurCase(grilleCases[7][0]);
        new Tour(this, Couleur.NOIR).allerSurCase(grilleCases[0][7]);
        new Tour(this, Couleur.NOIR).allerSurCase(grilleCases[7][7]);

        // Cavaliers
        new Cavalier(this, Couleur.BLANC).allerSurCase(grilleCases[1][0]);
        new Cavalier(this, Couleur.BLANC).allerSurCase(grilleCases[6][0]);
        new Cavalier(this, Couleur.NOIR).allerSurCase(grilleCases[1][7]);
        new Cavalier(this, Couleur.NOIR).allerSurCase(grilleCases[6][7]);

        // Fous
        new Fou(this, Couleur.BLANC).allerSurCase(grilleCases[2][0]);
        new Fou(this, Couleur.BLANC).allerSurCase(grilleCases[5][0]);
        new Fou(this, Couleur.NOIR).allerSurCase(grilleCases[2][7]);
        new Fou(this, Couleur.NOIR).allerSurCase(grilleCases[5][7]);

        // Pions
        for (int i = 0; i < 8; i++)
        {
            new Pion(this, Couleur.BLANC).allerSurCase(grilleCases[i][1]);
            new Pion(this, Couleur.NOIR).allerSurCase(grilleCases[i][6]);
        }

        setChanged();
        notifyObservers();
    }

    
    public void deplacerPiece(Case c1, Case c2)
    {
        if (c1.piece != null)
        {
            c1.piece.allerSurCase(c2);
            c1.quitterLaCase();
        }

        setChanged();
        notifyObservers();
    }
    
    public boolean contenuDansGrille(int x, int y)
    {
        return x >= 0 && x < SIZE_X && y >= 0 && y < SIZE_Y;
    }
    
    private Case caseALaPosition(Point p) {
        Case retour = null;
        
        if (contenuDansGrille(p.x, p.y)) {
            retour = grilleCases[p.x][p.y];
        }
        return retour;
    }


}
