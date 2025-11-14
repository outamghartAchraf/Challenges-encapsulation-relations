import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    private int id;
    private String nom;
    private List<Cours> coursSuivis;
    private Certification certification;

    public Etudiant(int id, String nom) {
        this.id = id;
        this.nom = nom;
        this.coursSuivis = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void inscrire(Cours c){
        this.coursSuivis.add(c);
    }

    public void AfficherCoursSuivis() {
       System.out.println(coursSuivis);
    }

   public void attribuerCertification(Certification c){
        this.certification = c ;
   }

   public void AfficherDetails(){
        System.out.println("Id : " + this.id);
       System.out.println("Nom : " + this.nom);
       System.out.println("=== list courses ===");
       for(Cours c : coursSuivis) {
           System.out.println("Title" + c.getTitre());
       }
       System.out.println("=== certification ===");
       System.out.println("Title : " +certification.getTitre());
       System.out.println("DateObtention : " +certification.getDateObtention());

   }

    @Override
    public String toString() {
        return "Etudiant{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", coursSuivis=" + coursSuivis +
                '}';
    }
}
