import java.util.GregorianCalendar;

public class Personne {

    private char genre;                     // 'M' ou 'F'
    private String prenom;
    private String nom;
    private GregorianCalendar dateNaissance;
    private PorteMonnaie portemonnaie;

    public Personne() {
        this.genre = 'M';
        this.prenom = "Inconnu";
        this.nom = "Inconnu";
        this.dateNaissance = new GregorianCalendar(2000, 0, 1);
        this.portemonnaie = new PorteMonnaie();
    }

    public Personne(char genre, String prenom, String nom, String dateStr, int somme) {
        // Vérification du genre
        if (genre == 'M' || genre == 'F') {
            this.genre = genre;
        } else {
            this.genre = 'M'; // valeur par défaut
        }

        this.prenom = prenom;
        this.nom = nom;

        String[] parties = dateStr.split("/");
        int jour  = Integer.parseInt(parties[0]);
        int mois  = Integer.parseInt(parties[1]) - 1;
        int annee = Integer.parseInt(parties[2]);
        this.dateNaissance = new GregorianCalendar(annee, mois, jour);

        this.portemonnaie = new PorteMonnaie(somme);
    }

    public Personne(Personne autre) {
        this.genre  = autre.genre;
        this.prenom = autre.prenom;
        this.nom    = autre.nom;
        this.dateNaissance = new GregorianCalendar(
                autre.dateNaissance.get(GregorianCalendar.YEAR),
                autre.dateNaissance.get(GregorianCalendar.MONTH),
                autre.dateNaissance.get(GregorianCalendar.DATE)
        );
        this.portemonnaie = new PorteMonnaie(autre.portemonnaie);
    }

    public char getGenre()                        { return genre; }
    public String getPrenom()                     { return prenom; }
    public String getNom()                        { return nom; }
    public GregorianCalendar getDateNaissance()   { return dateNaissance; }
    public PorteMonnaie getPortemonnaie()         { return portemonnaie; }

    public void setGenre(char genre) {
        if (genre == 'M' || genre == 'F') this.genre = genre;
    }
    public void setPrenom(String prenom)              { this.prenom = prenom; }
    public void setNom(String nom)                    { this.nom = nom; }
    public void setDateNaissance(GregorianCalendar d) { this.dateNaissance = d; }
    public void setPortemonnaie(PorteMonnaie p)       { this.portemonnaie = p; }

    public boolean equals(Object o) {
        if (o instanceof Personne) {
            Personne autre = (Personne) o;
            return this.genre == autre.genre
                    && this.prenom.equals(autre.prenom)
                    && this.nom.equals(autre.nom);
        }
        return false;
    }

    public String toString() {
        String civilite = (this.genre == 'M') ? "Mr" : "Mme";

        String[] moisNoms = {"jan.", "fév.", "mars", "avr.", "mai", "juin",
                "juil.", "août", "sept.", "oct.", "nov.", "déc."};
        int mois  = this.dateNaissance.get(GregorianCalendar.MONTH); // 0 à 11
        int jour  = this.dateNaissance.get(GregorianCalendar.DATE);
        int annee = this.dateNaissance.get(GregorianCalendar.YEAR);

        String nePart = (this.genre == 'M') ? "né" : "née";

        return civilite + " " + this.prenom + " " + this.nom
                + ", " + nePart + " le " + jour + " " + moisNoms[mois] + " " + annee
                + ", possède :\n" + this.portemonnaie.toString();
    }

    public boolean donneA(Personne p, int argent) {
        if (argent <= 0) return false;
        if (this.portemonnaie.retirer(argent)) {
            p.portemonnaie.ajouter(argent);
            return true;
        }
        return false; // pas assez d'argent
    }

    public boolean recoitDe(Personne p, int argent) {
        return p.donneA(this, argent);
    }
}