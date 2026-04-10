import java.time.LocalDate;

public class PersonnelCabine extends Employe{

    private String qualification;

    public PersonnelCabine(int identifiant, String nom, String adresse, String contact, int numeroEmploye, LocalDate dateEmbauche, String qualification) {
        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);
        this.qualification = qualification;
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos()
                + "\nQualifications : " + this.qualification
                + "\nRole : " + obtenirRole();

    }

    @Override
    public String obtenirRole() {
        return "Personnel de cabine";
    }
}
