package tp5;

abstract class Abonnement {
    private String nom;
    private double prixBase;
    private int nbProfils;

    public Abonnement(String nom, double prixBase, int nbProfils) {
        this.nom = nom;
        this.prixBase = (prixBase > 0) ? prixBase : 50.0; // valeur par défaut
        this.nbProfils = (nbProfils > 0) ? nbProfils : 1;
    }

    // Getters
    public String getNom() { return nom; }
    public double getPrixBase() { return prixBase; }
    public int getNbProfils() { return nbProfils; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setPrixBase(double prixBase) {
        this.prixBase = (prixBase > 0) ? prixBase : this.prixBase;
    }
    public void setNbProfils(int nbProfils) {
        this.nbProfils = (nbProfils > 0) ? nbProfils : 1;
    }

    // Méthodes
    public boolean estPartageFamilial() {
        return nbProfils >= 3;
    }

    public void afficherInfos() {
        System.out.println("Nom: " + nom);
        System.out.println("Prix de base: " + prixBase);
        System.out.println("Nombre de profils: " + nbProfils);
        System.out.println("Partage familial: " + estPartageFamilial());
    }

    // Méthodes abstraites
    public abstract double calculerCoutMensuel();
    public abstract int calculerScoreSatisfaction();
}