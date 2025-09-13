package exercice1;

public class Item implements Comparable<Item> {
    private String nom;
    private int quantite;

    public Item(String nom, int quantite) {
        this.nom = nom;
        this.quantite = quantite;
    }

    public String getNom() { return nom; }
    public int getQuantite() { return quantite; }

    public void setQuantite(int q) { this.quantite = q; }

    @Override
    public String toString() {
        return nom + " (x" + quantite + ")";
    }

    /** Pour trier les articles par nom alphabétique */
    @Override
    public int compareTo(Item other) {
        return this.nom.compareToIgnoreCase(other.nom);
    }
}
