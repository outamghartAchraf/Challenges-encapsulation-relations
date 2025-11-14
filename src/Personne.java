public class Personne {
    private String nom;
    private int age;
    private Passeport passeport;

    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;

    }

    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    public Passeport getPasseport() {
        return passeport;
    }

    public void afficherInfos(){
        System.out.println("Nom : " + getNom());
        System.out.println("Age : " + getAge());

        if (passeport != null) {
            System.out.println("Passeport : ");
            passeport.afficherInfosPasseport();
        } else {
            System.out.println("passeport Not Found");
        }
    }

    public void assignerPasseport(Passeport p){
        this.passeport = p ;
    }
}
