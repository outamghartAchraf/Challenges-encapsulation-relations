import java.util.ArrayList;
import java.util.List;

public class Livre {

    private int isbn ;
    private String titre;
    private String auteur;
    private List<Auteur> auteurs;

    public Livre(int isbn, String titre) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteurs = new ArrayList<>() ;
    }

    public Livre(int isbn, String titre, String auteur) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public  void ajouterAuteur(Auteur a){
        this.auteurs.add(a);
    }

    public void AfficherAuteurs(){
        System.out.println("==== list auteurs ====");
        for (Auteur a : auteurs) {
            System.out.println("Nom: " + a.getNom());

        }
    }

    @Override
    public String toString() {
        return "Livre{" +
                "isbn=" + isbn +
                ", titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                '}';
    }
}
