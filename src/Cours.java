import java.util.ArrayList;
import java.util.List;

public class Cours {
    int id;
    String titre;
    String description ;
    List<Etudiant> inscrits ;

    public Cours(int id, String titre, String description) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.inscrits = new ArrayList<>();
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getTitre(){
        return titre;
    }
    public void setTitre(String titre){
        this.titre = titre;
    }
    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description;
    }

    public void ajouterEtudiant(Etudiant e){
        this.inscrits.add(e);
    }

    public void AfficherEtudiant() {
        System.out.println(inscrits);
    }


    @Override
    public String toString() {
        return "Cours{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
