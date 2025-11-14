import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {
    private String nom;
    List<Livre> livres;

    public Bibliotheque(String nom) {
        this.nom = nom;
        this.livres = new ArrayList<>();

    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void ajouterLivre(Livre l){
        this.livres.add(l);
    }

    public void supprimerLivre(Livre l) {
        this.livres.remove(l);
    }

    public void  afficherLivres() {
        System.out.println("=======liste de livre ========");
        for (Livre l : livres) {
            System.out.println("Isbn :" + l.getIsbn());
            System.out.println("Titre :" + l.getTitre());
            System.out.println("Auteur : " + l.getAuteur());
        }
    }

    @Override
    public String toString() {
        return "Bibliotheque{" +
                "nom='" + nom + '\'' +
                ", livres=" + livres +
                '}';
    }
}
