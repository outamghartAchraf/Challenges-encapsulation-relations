import java.util.ArrayList;
import java.util.List;

public class Auteur {
    private String nom;
    List<Livre> livresEcrits;

    public Auteur(String nom) {
        this.nom = nom;
        this.livresEcrits = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void ajouterLivre(int isbn, String titre ){
        Livre l = new Livre(isbn, titre);
        this.livresEcrits.add(l);
    }

    public void AfficherLivres(){
        System.out.println("==== list livres ====");
        for (Livre l : livresEcrits) {
            System.out.println("Isbn: " + l.getIsbn());
            System.out.println("Title: " + l.getTitre());

        }
    }


    @Override
    public String toString() {
        return "Auteur{" +
                "nom='" + nom + '\'' +
                ", livresEcrits=" + livresEcrits +
                '}';
    }
}
