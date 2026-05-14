package app.models;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Cageot {
    private final int MAX_NBRE_BOUTEILLES = 12;
    private Bouteille[] bouteilles;
    private String identifiant;

    public Cageot(String identifiant) {
        this.bouteilles = new Bouteille[0];
        this.identifiant = identifiant;
    }

    public void ajouterBouteille(Bouteille bouteille) {
        if (bouteilles.length < MAX_NBRE_BOUTEILLES) {
            Bouteille[] tempTable = new Bouteille[bouteilles.length + 1];
            for (int i = 0; i < bouteilles.length; i++) {
                tempTable[i] = bouteilles[i];
            }
            tempTable[tempTable.length - 1] = bouteille;
            bouteilles = tempTable;
        }
    }

    public void prendreBouteille(Bouteille bouteille) {
        if (bouteilles.length > 0) {
            Bouteille[] tempTable = new Bouteille[bouteilles.length - 1];
            for (int i = 0; i < tempTable.length; i++) {
                tempTable[i] = bouteilles[i];
            }
            bouteilles = tempTable;
        }
    }

    public int nombreBouteillesStockees() {
        return bouteilles.length;
    }

    public int nombrePlacesDisponibles() {
        return (MAX_NBRE_BOUTEILLES - bouteilles.length);
    }

    public void BouteillesStockees() {
        System.out.println("Voici les bouteilles stockees dans le caegot " + getIdentifiant() + " :");
        for (int i = 0; i < bouteilles.length; i++) {
            System.out.println(bouteilles[i]);
        }
    }

    public double prixTotalCageot() {
        double toReturn = 0;
        for (int i = 0; i < bouteilles.length; i++) {
            toReturn += bouteilles[i].getPrix();
        }
        return toReturn;
    }

    public Bouteille[] getBouteilles() {
        return bouteilles;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    @Override
    public String toString() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.ENGLISH);
        DecimalFormat reel = new DecimalFormat("00", symbols);
        String toReturn = "Cageot '" + getIdentifiant() + "' avec " + reel.format(nombreBouteillesStockees()) + "/"
                + MAX_NBRE_BOUTEILLES + " bouteilles";
        return toReturn;
    }
}
