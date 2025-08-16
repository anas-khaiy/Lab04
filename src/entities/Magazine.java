package entities;

public class Magazine extends Document {
    private int numero;

    public Magazine(String titre, int numero) {
        super(titre);
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Magazine [numEnreg=" + getNumEnreg() + ", titre=" + getTitre() + ", numero=" + numero + "]";
    }
}
