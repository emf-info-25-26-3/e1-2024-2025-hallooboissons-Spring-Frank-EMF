package app.models;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Bouteille {
    private String nom;
    private double prix;
    private double contenance;
    private double remplissage;
    private boolean enVerre;

    public Bouteille(String nom, double prix, double contenance, boolean enVerre) {
        this.nom = nom;
        this.prix = prix;
        this.contenance = contenance;
        this.remplissage = 100;
        this.enVerre = enVerre;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public double getRemplissage() {
        return remplissage;
    }

    public double getContenance() {
        return contenance;
    }

    public boolean getenVerre() {
        return enVerre;
    }

    public void setRemplissage(double remplissage) {
        this.remplissage = remplissage;
    }

    @Override
    public String toString() {
        String toReturn = "Bouteille '" + getNom() + "' de " + getContenance() + "L en ";
        if (getenVerre() == true) {
            toReturn += "verre";
        } else {
            toReturn += "plastique";
        }
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.ENGLISH);
        DecimalFormat reel = new DecimalFormat("##0.00", symbols);
        toReturn += " a " + reel.format(getPrix()) + " Frs - ";
        if (getContenance() == 0) {
            toReturn += "vide";
        } else if (getContenance() == 100) {
            toReturn += "pleine";
        } else {
            toReturn += "entamee";
        }
        return toReturn;
    }
}
