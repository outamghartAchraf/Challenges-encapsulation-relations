public class Voiture {
    private String immatriculation;
    private String marque;
    private String modele;
    private CarteGrise carteGrise ;

    public Voiture(String immatriculation, String marque, String modele) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public void  lierCarteGrise(CarteGrise c){
      this.carteGrise = c ;
    }

    public void AfficherDetails() {
        System.out.println("===== Voiture ====");
        System.out.println("Immatriculation : " + this.immatriculation);
        System.out.println("Marque : " + this.marque);
        System.out.println("Modele : " + this.modele);

        System.out.println("===== CarteGrise ====");

        if(this.carteGrise != null) {
            this.carteGrise.AfficherInfo();
        }else{
            System.out.println("carteGrise not found");
        }

    }

    @Override
    public String toString() {
        return "Voiture{" +
                "immatriculation='" + immatriculation + '\'' +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                '}';
    }
}
