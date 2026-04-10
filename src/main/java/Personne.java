public abstract class Personne {

    private int identifiant;
    private String nom;
    private String adresse;
    private String contact;     // Numéro téléphone

    public Personne(int identifiant, String nom, String adresse, String contact){
        this.identifiant = identifiant;
        this.nom = nom;
        this.adresse = adresse;
        this.contact = contact;
    }

    public String obtenirInfos(){
        return
                "Identifiant : " + this.identifiant
                + "\nAdresse : " + this.adresse
                + "\nNom : " + this.nom
                + "\nContact : " + this.contact;
    }
}
