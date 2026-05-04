public class Main {

    public static void main(String[] args) {

        System.out.println("=== Test de PorteMonnaie ===");

        PorteMonnaie pm1 = new PorteMonnaie(152);
        System.out.println("pm1 contient :\n" + pm1);

        PorteMonnaie pm2 = new PorteMonnaie(-50); // valeur invalide → 0
        System.out.println("pm2 (négatif interdit) : " + pm2.getSomme()); // affiche 0

        pm1.ajouter(20);
        System.out.println("Après ajouter(20) : " + pm1.getSomme()); // 172

        boolean ok = pm1.retirer(200);
        System.out.println("Retrait de 200 possible ? " + ok); // false

        System.out.println("\n=== Test de Personne ===");

        Personne remi = new Personne('M', "Rémi", "Synave", "26/11/1988", 152);
        System.out.println(remi);

        Personne alice = new Personne('F', "Alice", "Dupont", "01/03/1995", 50);
        System.out.println(alice);

        System.out.println("\n=== Test de transfert d'argent ===");

        boolean transfert = remi.donneA(alice, 30);
        System.out.println("Rémi donne 30€ à Alice : " + transfert);
        System.out.println("Rémi après : " + remi.getPortemonnaie().getSomme() + "€");
        System.out.println("Alice après : " + alice.getPortemonnaie().getSomme() + "€");

        System.out.println("\n=== Test constructeur par copie ===");
        Personne copieRemi = new Personne(remi);
        System.out.println("Copie de Rémi :\n" + copieRemi);
    }
}