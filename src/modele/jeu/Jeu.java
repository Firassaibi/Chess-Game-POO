    package modele.jeu;

    import modele.jeu.piece.Couleur;
import modele.plateau.Plateau;

    public class Jeu extends Thread
    {
        private Plateau plateau;
        private Joueur j1;
        private Joueur j2;
        private Joueur joueurCourant;
        protected Coup coupRecu;


        public Jeu()
        {
            plateau = new Plateau();

            j1 = new Joueur(this);
            j2 = new Joueur(this);
            
            start();

        }

        public Plateau getPlateau()
        {
            return plateau;
        }

        public Couleur getCouleurJoueurCourant()
        {
            Couleur couleur;

            if (joueurCourant == j1)
            {
                couleur = Couleur.BLANC;
            }
            else
            {
                couleur = Couleur.NOIR;
            }

            return couleur;
        }

        public void envoyerCoup(Coup c)
        {
            coupRecu = c;

            synchronized (this)
            {
                notify();
            }
        }


        public void appliquerCoup(Coup coup)
        {
            plateau.deplacerPiece(coup.dep, coup.arr);
        }

        public void run()
        {
            jouerPartie();
        }

        public void jouerPartie()
        {        
            joueurCourant = j1;

            while (true)
            {
                joueurCourant.setTour(true);
                Coup c = joueurCourant.getCoup();
                appliquerCoup(c);
        
                // Alterner les joueurs
                joueurCourant = (joueurCourant == j1) ? j2 : j1;
            }
        }       
    }
