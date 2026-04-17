import java.time.LocalDate;
import java.util.ArrayList;

public class Vol {

    private String numeroVol;
    private String paysOrigine;
    private String paysDestination;
    private LocalDate dateHeureDepart;
    private LocalDate getDateHeureArrivee;
    private String etat;
    private Avion avion;
    private Aeroport aeroportDepart;
    private Aeroport aeroportArrivee;
    private Pilote pilote;
    private ArrayList<Employe> equipageAvion = new ArrayList<>();

    public Vol(String paysOrigine, String paysDestination, LocalDate dateHeureDepart, LocalDate getDateHeureArrivee, String etat, Avion avion, Aeroport aeroportDepart, Aeroport aeroportArrivee, String numeroVol) {
        this.paysOrigine = paysOrigine;
        this.paysDestination = paysDestination;
        this.dateHeureDepart = dateHeureDepart;
        this.getDateHeureArrivee = getDateHeureArrivee;
        this.etat = etat;
        this.avion = avion;
        this.aeroportDepart = aeroportDepart;
        this.aeroportArrivee = aeroportArrivee;
        this.numeroVol = numeroVol;
    }

    public String getNumeroVol() { return numeroVol; }
    public String getPaysOrigine() { return paysOrigine; }
    public String getPaysDestination() { return paysDestination; }
    public LocalDate getDateHeureDepart() { return dateHeureDepart; }
    public LocalDate getDateHeureArrivee() { return getDateHeureArrivee; }
    public String getEtat() { return etat; }

    public void setPilote(Pilote pilote) { this.pilote = pilote; }
    public void setAvion(Avion avion) { this.avion = avion; }

    public void ajouterMembreEquipage(Employe employe) {
        this.equipageAvion.add(employe);
    }

    public void annulerVol() {
        this.etat = "Annulé";
    }
}
