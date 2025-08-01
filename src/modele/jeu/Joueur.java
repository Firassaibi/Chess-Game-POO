package modele.jeu;

public class Joueur {
    private Jeu jeu;
    private boolean monTour = false;

    public Joueur(Jeu jeu)
    {
        this.jeu = jeu;
    }

    public synchronized void setTour(boolean monTour)
    {
        this.monTour = monTour;
        if (monTour)
        {
            notify(); // Réveille le joueur si c’est son tour
        }
    }

    public Coup getCoup()
    {
        // Attendre son tour
        synchronized (this)
        {
            while (!monTour)
            {
                try
                {
                    wait();
                }
                catch (InterruptedException e)
                {
                    e.printStackTrace();
                }
            }
            monTour = false; // Consommer le tour
        }

        // Attendre qu’un coup soit envoyé par l’extérieur
        synchronized (jeu)
        {
            try
            {
                jeu.wait();
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }

        return jeu.coupRecu;
    }
}
