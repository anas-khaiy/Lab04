
import java.util.Scanner;
import entities.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la capacité de la bibliothèque : ");
        int n = sc.nextInt();
        sc.nextLine(); // vider buffer

        Bibliotheque biblio = new Bibliotheque(n);

        // Initialisation avec 2 documents
        biblio.ajouter(new Livre("Le Petit Prince", "Antoine de Saint-Exupéry"));
        biblio.ajouter(new Magazine("Science et Vie", 120));

        int choix;
        do {
            System.out.println("\n--- Menu Bibliothèque ---");
            System.out.println("1. Afficher les documents");
            System.out.println("2. Ajouter un document");
            System.out.println("3. Supprimer un document");
            System.out.println("4. Rechercher un document par numEnreg");
            System.out.println("5. Afficher les auteurs");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    biblio.afficherDocuments();
                    break;
                case 2:
                    System.out.print("Type (1: Livre, 2: Magazine) : ");
                    int type = sc.nextInt();
                    sc.nextLine();
                    if (type == 1) {
                        System.out.print("Titre : ");
                        String titre = sc.nextLine();
                        System.out.print("Auteur : ");
                        String auteur = sc.nextLine();
                        biblio.ajouter(new Livre(titre, auteur));
                    } else if (type == 2) {
                        System.out.print("Titre : ");
                        String titre = sc.nextLine();
                        System.out.print("Numéro : ");
                        int num = sc.nextInt();
                        sc.nextLine();
                        biblio.ajouter(new Magazine(titre, num));
                    }
                    break;
                case 3:
                    System.out.print("Numéro d'enregistrement à supprimer : ");
                    int numSupp = sc.nextInt();
                    Document dSupp = biblio.document(numSupp);
                    if (dSupp != null && biblio.supprimer(dSupp)) {
                        System.out.println("Document supprimé.");
                    } else {
                        System.out.println("Document introuvable.");
                    }
                    break;
                case 4:
                    System.out.print("Numéro d'enregistrement à rechercher : ");
                    int num = sc.nextInt();
                    Document d = biblio.document(num);
                    if (d != null) {
                        System.out.println("Document trouvé : " + d);
                    } else {
                        System.out.println("Document introuvable.");
                    }
                    break;
                case 5:
                    biblio.afficherAuteurs();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 0);

        sc.close();
    }
}
