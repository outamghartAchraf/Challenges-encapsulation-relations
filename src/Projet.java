import java.util.ArrayList;
import java.util.List;

public class Projet {
    private String nom;
    private List<Employe> equipe;

    public Projet(String nom) {
        this.nom = nom;
        this.equipe = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void ajouterEmploye(Employe emp){
        this.equipe.add(emp);
    }

    public void AfficherEmployes(){
        System.out.println("===== list Employer ======");
        for (Employe emp : equipe) {
            System.out.println("Nom : " + emp.getNom());


        }
    }


    @Override
    public String toString() {
        return "Projet{" +
                "nom='" + nom + '\'' +
                ", equipe=" + equipe +
                '}';
    }
}
