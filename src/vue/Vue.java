package vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Observer;
import java.util.Observable;
import java.util.ArrayList;
import modele.jeu.piece.*;
import modele.plateau.*;
import modele.jeu.*;



public class Vue extends JFrame implements Observer {
    private static final int WINDOW_WIDTH = 1280;
    private static final int WINDOW_HEIGHT = 720;
    private final int pixelsParCaseEnX = WINDOW_HEIGHT/Plateau.SIZE_X;
    private final int pixelsParCaseEnY = WINDOW_HEIGHT/Plateau.SIZE_Y;
    private final Color couleurHighlight = new Color(255, 255, 102);
    private final Color couleurCaseClair = new Color(190, 157, 103);
    private final Color couleurCaseFonce = new Color(140, 95, 56);


    private Plateau plateau;
    private JLabel[][] tabJLabel;

    private ImageIcon[] icoRoi;
    private ImageIcon[] icoDame;
    private ImageIcon[] icoTour;
    private ImageIcon[] icoCavalier;
    private ImageIcon[] icoFou;
    private ImageIcon[] icoPion;

    public Vue(Jeu jeu)
    {
        this.plateau = jeu.getPlateau();
        
        icoRoi = new ImageIcon[2];
        icoDame = new ImageIcon[2];
        icoTour = new ImageIcon[2];
        icoCavalier = new ImageIcon[2];
        icoFou = new ImageIcon[2];
        icoPion = new ImageIcon[2];

        chargerLesIcones();
        construireInterface(Plateau.SIZE_X, Plateau.SIZE_Y);
        plateau.addObserver(this);
        mettreAJourAffichage();
    }

    private void chargerLesIcones()
    {
        /*Pieces Blanches */
        icoRoi[0] = chargerIcone("Images/piece/wK.png");
        icoDame[0] = chargerIcone("Images/piece/wQ.png");
        icoTour[0] = chargerIcone("Images/piece/wR.png");
        icoCavalier[0] = chargerIcone("Images/piece/wN.png");
        icoFou[0] = chargerIcone("Images/piece/wB.png");
        icoPion[0] = chargerIcone("Images/piece/wP.png");
        
        /*Pieces Noir */
        icoRoi[1] = chargerIcone("Images/piece/bK.png");
        icoDame[1] = chargerIcone("Images/piece/bQ.png");
        icoTour[1] = chargerIcone("Images/piece/bR.png");
        icoCavalier[1] = chargerIcone("Images/piece/bN.png");
        icoFou[1] = chargerIcone("Images/piece/bB.png");
        icoPion[1] = chargerIcone("Images/piece/bP.png");
    }


    private ImageIcon chargerIcone(String path)
    {
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(pixelsParCaseEnX, pixelsParCaseEnY, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    private void construireInterface(int sizeX, int sizeY)
    {
        setTitle("Projet oo_chess");
        setResizable(false);
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    
        getContentPane().setLayout(new BorderLayout());
    
        JPanel panelEchiquier = new JPanel(new GridLayout(sizeY, sizeX));
        panelEchiquier.setPreferredSize(new Dimension(WINDOW_HEIGHT, WINDOW_HEIGHT));
        tabJLabel = new JLabel[sizeX][sizeY];
    
        for (int y = 0; y < sizeY; y++)
        {
            for (int x = 0; x < sizeX; x++)
            {
                JLabel label = new JLabel();
                label.setOpaque(true);
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setBackground((y + x) % 2 == 0 ? couleurCaseClair : couleurCaseFonce);
                label.setPreferredSize(new Dimension(pixelsParCaseEnX, pixelsParCaseEnY));
    
                panelEchiquier.add(label);
                tabJLabel[x][y] = label;
            }
        }
    
        JPanel panelMenu = new JPanel();
        panelMenu.setPreferredSize(new Dimension(560, 720));
        panelMenu.setBackground(Color.DARK_GRAY);
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS));
    
        getContentPane().add(panelEchiquier, BorderLayout.WEST);
        getContentPane().add(panelMenu, BorderLayout.CENTER);
    
        setVisible(true);
    }
    

    public void setCaseMouseListener(int x, int y, MouseListener listener)
    {
        tabJLabel[x][y].addMouseListener(listener);
    }

    public Case getCase(int x, int y)
    {
        return plateau.getCases()[x][y];
    }

    private ImageIcon getIconForPiece(Piece p)
    {
        if (p == null) return null;
        
        int colorIndex = (p.getCouleur() == Couleur.BLANC) ? 1 : 0;
        if (p instanceof Roi) return icoRoi[colorIndex];
        if (p instanceof Dame) return icoDame[colorIndex];
        if (p instanceof Tour) return icoTour[colorIndex];
        if (p instanceof Fou) return icoFou[colorIndex];
        if (p instanceof Cavalier) return icoCavalier[colorIndex];
        if (p instanceof Pion) return icoPion[colorIndex];
        
        return null;
}


    public void mettreAJourAffichage()
    {
        for (int y = 0; y < Plateau.SIZE_Y; y++)
        {
            for (int x = 0; x < Plateau.SIZE_X; x++)
            {
                Piece p = plateau.getCases()[x][y].getPiece();
                ImageIcon img = getIconForPiece(p);
                tabJLabel[x][y].setIcon(img);
            }
        }
    }

    public void resetCouleursCases()
    {
        for (int y = 0; y < Plateau.SIZE_Y; y++)
        {
            for (int x = 0; x < Plateau.SIZE_X; x++)
            {
                Color c = (x + y) % 2 == 0 ? couleurCaseClair : couleurCaseFonce;
                tabJLabel[x][y].setBackground(c);
            }
        }
    }

    public void highlightCasesAccessibles(ArrayList<Case> cases)
    {
        for (Case c : cases)
        {
            Point p = plateau.getPoint(c);
            if (p != null)
            {
                tabJLabel[p.x][p.y].setBackground(couleurHighlight);
            }
        }
    }

    @Override
    public void update(Observable o, Object arg)
    {
        SwingUtilities.invokeLater(this::mettreAJourAffichage);
    }
}