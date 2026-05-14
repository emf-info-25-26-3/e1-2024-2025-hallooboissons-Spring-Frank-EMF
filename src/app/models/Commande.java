package app.models;

public class Commande {
    private final int MAX_NBRE_CAGEOT = 8;

    private Client client;
    private Cageot[] cageotsALivrer;

    public Commande(Client client) {
        this.client = client;
        this.cageotsALivrer = new Cageot[0];
    }

    public void ajouterCageot(Cageot cageot) {
        if (cageotsALivrer.length < MAX_NBRE_CAGEOT) {
            Cageot[] tempTable = new Cageot[cageotsALivrer.length + 1];
            for (int i = 0; i < cageotsALivrer.length; i++) {
                tempTable[i] = cageotsALivrer[i];
            }
            tempTable[tempTable.length - 1] = cageot;
            cageotsALivrer = tempTable;
        }
    }

    public void prendreCageot(Cageot cageot) {
        if (cageotsALivrer.length > 0) {
            Cageot[] tempTable = new Cageot[cageotsALivrer.length - 1];
            for (int i = 0; i < tempTable.length; i++) {
                tempTable[i] = cageotsALivrer[i];
            }
            cageotsALivrer = tempTable;
        }
    }

    public void annulerCommande() {
        cageotsALivrer = new Cageot[0];
    }

    public void listeCageotsALivrer() {
        // System.out.println("Voici les cageots stockees dans la commande de " +
        // getClient() + " :");
        //
        // for (int i = 0; i < cageots.length; i++) {
        // System.out.println(cageots[i]);
        // }
        System.out.println("La commande contient " + cageotsALivrer.length + " cageots");

    }

    public double prixTotal() {
        double toReturn = 0;
        for (int i = 0; i < cageotsALivrer.length; i++) {
            toReturn += cageotsALivrer[i].prixTotalCageot();
        }
        return toReturn;
    }

    public Cageot[] getCageots() {
        return cageotsALivrer;
    }

    public Client getClient() {
        return client;
    }
}
