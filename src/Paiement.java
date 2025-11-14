public class Paiement {

    private double montant;
    private String date;

    public Paiement(double montant, String date) {
        this.montant = montant;
        this.date = date;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }



    @Override
    public String toString() {
        return "Paiement{" +
                "montant=" + montant +
                ", date='" + date + '\'' +
                '}';
    }
}
