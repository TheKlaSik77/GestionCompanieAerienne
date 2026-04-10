import java.time.LocalDate;

public class Pilote extends Employe{

    private String numeroLicence;
    private int nombreHeuresVol;

    public Pilote(int identifiant, String nom, String adresse, String contact, int numeroEmploye, LocalDate dateEmbauche, String numeroLicence, int nombreHeuresVol) {
        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);
        this.numeroLicence = numeroLicence;
        this.nombreHeuresVol = nombreHeuresVol;
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos()
                + "\nNuméro Licence : " + this.numeroLicence
                + "\nNombre d'heures de vol : " + this.nombreHeuresVol
                + "\nRole : " + obtenirRole();
    }

    @Override
    public String obtenirRole() {
        return "Pilote";
    }


    //public String obtenirVols(){}
}
