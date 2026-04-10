import java.time.LocalDate;

public abstract class Employe extends Personne{
    private int numeroEmploye;
    private LocalDate dateEmbauche;

    public Employe(int identifiant, String nom, String adresse, String contact, int numeroEmploye, LocalDate dateEmbauche){
        super(identifiant, nom, adresse, contact);
        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche = dateEmbauche;
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos()
                + "\nNuméro Employé : " + numeroEmploye
                + "\nDate d'embauche : " + dateEmbauche;
    }

    public abstract String obtenirRole();
}
