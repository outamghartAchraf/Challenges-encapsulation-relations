
void main() {

    // challenge 1
    Personne p1 = new Personne("achraf", 25);
    Passeport pass1 = new Passeport(16, "marocain", "2029");

   // p1.assignerPasseport(pass1);
    //p1.afficherInfos();

    // chanllenge 2
  Cours c = new Cours(1, "java", "learn java");
  Cours c1 = new Cours(2, "python", "learn python");
  Instructeur i = new Instructeur(1,"achraf", "developper");

  //i.ajouterCours(c);
  //i.ajouterCours(c1);
  //i.afficherCours();

  // challenge 3
    Etudiant e1 = new Etudiant(1, "achraf");
    Cours c2 = new Cours(1, "c" , "learn c");
    //e1.inscrire(c2);
    //e1.AfficherCoursSuivis();

   // c2.ajouterEtudiant(e1);
   // c2.AfficherEtudiant();

    // challenge 4
   Produit pro1 = new Produit("pc portable", 5000, 2 );
   Produit pro2 = new Produit("mobile phone", 1000, 5 );

   Commande com = new Commande(1);
   com.ajouterProduit(pro1);
   com.ajouterProduit(pro2);
    com.calculerTotal();

    // challenge 5
   Voiture v1 = new Voiture("hacke", "odi", "e2025");
   CarteGrise card = new CarteGrise(2025, 34);

  // v1.lierCarteGrise(card);
   //v1.AfficherDetails();

   // challenge 6

    Livre l1 = new Livre(1, "java", "achraf");
    Livre l2 = new Livre(2, "javascript", "outamghart");

    Bibliotheque b = new Bibliotheque("Achrafout");
   // b.ajouterLivre(l1);
    //b.ajouterLivre(l2);
    //b.afficherLivres();
    //b.supprimerLivre(l1);
    //b.afficherLivres();

    // challenge 7

    Auteur au = new Auteur("achraf");
    Livre l3 = new Livre(1, "cotlen");
    Livre l4 = new Livre(2, "c");

    au.ajouterLivre(1,"python");
    au.ajouterLivre(2,"c#");

   // au.AfficherLivres();

    //l3.ajouterAuteur(au);
    //l3.AfficherAuteurs();

    //challenge 8

   Facture f = new Facture(1);
   Paiement pay1 = new Paiement(1000, "2025-12-12");
   Paiement pay2 = new Paiement(3354, "2025-12-14");

   f.ajouterPaiement(pay1);
   f.ajouterPaiement(pay2);

   f.calculerTotalPaiements();

    // challenge 9

   Etudiant et1 = new Etudiant(1,"achraf");
   Certification cer1 = new Certification("java", "2025-12-12");

   et1.attribuerCertification(cer1);
   et1.AfficherDetails();

   // challenge 10
   Employe emp1 = new Employe("achraf");
   Projet project1 = new Projet("Ecommerce");

   emp1.ajouterProjet(project1);
   project1.ajouterEmploye(emp1);

   emp1.AfficherProjects();
   project1.AfficherEmployes();











}
