package tp5;

public class TestAbonnements {
    public static void main(String[] args) {

        Abonnement[] abonnements = {
            new AbonnementVideo("Netflix", 50, 4, true, true),
            new AbonnementMusique("Spotify", 30, 2, 25, true),
            new AbonnementJeux("GamePass", 60, 1, 55, 45)
        };

        System.out.println("=== AFFICHAGE DES ABONNEMENTS ===");

        for (Abonnement a : abonnements) {
            System.out.println("\n--- Abonnement ---");
            a.afficherInfos();
            System.out.println("Cout mensuel: " + a.calculerCoutMensuel());
            System.out.println("Score: " + a.calculerScoreSatisfaction());
        }

        System.out.println("\n=== TEST REDUCTION ===");

        Reducible[] reducibles = {
            (Reducible) abonnements[0],
            (Reducible) abonnements[1]
        };

        for (Reducible r : reducibles) {
            System.out.println("\n--- Test réduction ---");
            System.out.println("20%: " + r.appliquerReduction(20));
            System.out.println("50%: " + r.appliquerReduction(50));
        }
    }
}
