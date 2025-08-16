package entities;

public class Bibliotheque {
    private Document[] documents;
    private int compteur; // nb documents courants

    public Bibliotheque(int capacite) {
        this.documents = new Document[capacite];
        this.compteur = 0;
    }

    public boolean ajouter(Document doc) {
        if (compteur < documents.length) {
            documents[compteur++] = doc;
            return true;
        }
        return false;
    }

    public boolean supprimer(Document doc) {
        for (int i = 0; i < compteur; i++) {
            if (documents[i].equals(doc)) {
                documents[i] = documents[compteur - 1]; // remplacer par le dernier
                documents[--compteur] = null;
                return true;
            }
        }
        return false;
    }

    public Document document(int numEnrg) {
        for (int i = 0; i < compteur; i++) {
            if (documents[i].getNumEnreg() == numEnrg) {
                return documents[i];
            }
        }
        return null;
    }

    public void afficherDocuments() {
        for (int i = 0; i < compteur; i++) {
            System.out.println(documents[i]);
        }
    }

    public void afficherAuteurs() {
        for (int i = 0; i < compteur; i++) {
            if (documents[i] instanceof Livre) {
                Livre l = (Livre) documents[i];
                System.out.println(l.getAuteur());
            }
        }
    }
}
