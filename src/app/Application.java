package app;

import javax.swing.BoundedRangeModel;

import app.models.Bouteille;
import app.models.Cageot;
import app.models.Client;
import app.models.Commande;

public class Application {

    public static void main(String[] args) {
        Commande[] commandes = new Commande[10];
        Client client1 = new Client("Jean", "ducobu", "Bulle");
        Cageot cageot1 = new Cageot("X83H4");
        Bouteille bouteille1 = new Bouteille("Henniez rouge", 2.6, 1, true);
        cageot1.ajouterBouteille(bouteille1);
        cageot1.ajouterBouteille(bouteille1);
        cageot1.ajouterBouteille(bouteille1);
        cageot1.ajouterBouteille(bouteille1);
        cageot1.ajouterBouteille(bouteille1);
        cageot1.ajouterBouteille(bouteille1);
        Bouteille bouteille2 = new Bouteille("Henniez verte", 2.6, 1, true);
        cageot1.ajouterBouteille(bouteille2);
        cageot1.ajouterBouteille(bouteille2);
        cageot1.ajouterBouteille(bouteille2);
        cageot1.ajouterBouteille(bouteille2);
        cageot1.ajouterBouteille(bouteille2);
        cageot1.ajouterBouteille(bouteille2);

        Commande commande1 = new Commande(client1);
        commandes[0] = commande1;
        commande1.ajouterCageot(cageot1);

        Cageot cageot2 = new Cageot("X83H5");
        Bouteille bouteille3 = new Bouteille("Coca Cola", 3.85, 1.5, false);
        cageot2.ajouterBouteille(bouteille3);
        cageot2.ajouterBouteille(bouteille3);
        commande1.ajouterCageot(cageot2);

        Cageot cageot3 = new Cageot("X83H6");
        Bouteille bouteille4 = new Bouteille("Pepsi", 3.55, 1.5, false);
        cageot3.ajouterBouteille(bouteille4);
        Bouteille bouteille5 = new Bouteille("Sinalco", 4.25, 1.5, false);
        cageot3.ajouterBouteille(bouteille5);
        commande1.ajouterCageot(cageot3);

        Client client2 = new Client("mac", "haroni", "fribourg");
        Cageot cageot4 = new Cageot("X83H7");
        cageot4.ajouterBouteille(bouteille1);
        cageot4.ajouterBouteille(bouteille3);
        cageot4.ajouterBouteille(bouteille3);
        Commande commande2 = new Commande(client2);
        commande2.ajouterCageot(cageot4);
        commandes[1] = commande2;

        for (int i = 0; i < commandes.length; i++) {
            if (commandes[i] != null) {
                afficherCommande(commandes[i]);
            }
        }
    }

    public static void afficherCommande(Commande commande) {
        if (commande != null) {
            System.out.println("-----------------------------");
            System.out.println("Commande pour le client : " + commande.getClient());
            commande.listeCageotsALivrer();
            System.out.println("Le prix total de la commande est de " + commande.prixTotal() + " Frs");
        }
    }
}
