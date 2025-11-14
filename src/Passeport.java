public class Passeport {
    private int numero;
    private String nationalite;
    private String dateExpiration;

    public Passeport(int numero, String nationalite, String dateExpiration) {
        this.numero = numero;
        this.nationalite = nationalite;
        this.dateExpiration = dateExpiration;
    }

    public int getNumero() {
        return numero;
    }

    public String getNationalite() {
        return nationalite;
    }

    public String getDateExpiration() {
        return dateExpiration;
    }

    public void afficherInfosPasseport(){
        System.out.println("Numero : " + getNumero());
        System.out.println("Nationalite : " + getNationalite());
        System.out.println("DateExpiration : " + getDateExpiration());
    }
}
