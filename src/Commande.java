import java.util.ArrayList;
import java.util.List;

public class Commande {
    private int id;
    private List<Produit> produits;

    public Commande(int id) {
        this.id = id;
        this.produits = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void ajouterProduit(Produit p){
        produits.add(p);
    }

    public double calculerTotal() {
        double total = 0 ;
        for (Produit p : produits){
            total += p.getPrixUnitaire() * p.getQuantite() ;
        }
        System.out.println("Total : " + total);
        return total;

    }

    @Override
    public String toString() {
        return "Commande{" +
                "id=" + id +
                ", produits=" + produits +
                '}';
    }
}

