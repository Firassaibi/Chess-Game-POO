import modele.jeu.Jeu;
import vue.Vue;
import controleur.Controleur;

public class Main {
    public static void main(String[] args)
    {
        Jeu jeu = new Jeu();              // Modèle
        Vue vue = new Vue(jeu);           // Vue
        new Controleur(vue, jeu);         // Contrôleur
    }
}
