import java.util.ArrayList;
import java.util.List;

public class Employe {

    private String nom;
    private List<Projet> projets;

    public Employe(String nom) {
        this.nom = nom;
        this.projets = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void ajouterProjet(Projet projet){
        this.projets.add(projet);
    }

    public void AfficherProjects(){
        System.out.println("===== list projects ======");
        for (Projet p : projets) {
            System.out.println("Nom :" + p.getNom());

        }
    }


    @Override
    public String toString() {
        return "Employe{" +
                "nom='" + nom + '\'' +
                ", projets=" + projets +
                '}';
    }
}
