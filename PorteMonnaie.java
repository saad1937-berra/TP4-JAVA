public class PorteMonnaie {


    private int somme;

    public PorteMonnaie() {
        this.somme = 0;
    }

    public PorteMonnaie(int somme) {
        if (somme < 0) {
            this.somme = 0; // valeur invalide → on met 0
        } else {
            this.somme = somme;
        }
    }

    public PorteMonnaie(PorteMonnaie autre) {
        this.somme = autre.somme;
    }

    public int getSomme() {
        return this.somme;
    }

    public void setSomme(int somme) {
        if (somme >= 0) {
            this.somme = somme;
        }
    }

    public boolean equals(Object o) {
        if (o instanceof PorteMonnaie) {
            PorteMonnaie autre = (PorteMonnaie) o;
            return this.somme == autre.somme;
        }
        return false;
    }

    public String toString() {
        int billets = this.somme / 10;
        int pieces  = this.somme % 10;
        return billets + " billets de 10 euros\n" + pieces + " pièces de 1 euro";
    }

    public boolean ajouter(int argent) {
        if (argent < 0) {
            return false; // échec
        }
        this.somme += argent;
        return true; // succès
    }

    public boolean retirer(int argent) {
        if (argent < 0 || argent > this.somme) {
            return false; // échec
        }
        this.somme -= argent;
        return true;
    }
}
