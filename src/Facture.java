import java.util.ArrayList;
import java.util.List;

public class Facture {

    private int id;
    private List<Paiement> paiements;

    public Facture(int id) {
        this.id = id;
        this.paiements = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void ajouterPaiement(Paiement p){
        this.paiements.add(p);
    }

    public double calculerTotalPaiements(){
        double total = 0.0 ;
        for (Paiement p : paiements) {
            total += p.getMontant() ;
        }

        System.out.println("Total de paiments : " + total);
        return total;
    }
}
