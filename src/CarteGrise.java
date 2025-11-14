public class CarteGrise {
    private int numero;
    private Voiture proprietaire;
    private int dateEmission;

    public CarteGrise(int dateEmission, int numero) {
        this.dateEmission = dateEmission;
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(int dateEmission) {
        this.dateEmission = dateEmission;
    }

    public void AfficherInfo(){
        System.out.println("Numero : " + this.numero);
        System.out.println("Date dateEmission " + this.dateEmission);
    }

    @Override
    public String toString() {
        return "CarteGrise{" +
                "numero=" + numero +
                ", proprietaire=" + proprietaire +
                ", dateEmission=" + dateEmission +
                '}';
    }
}
