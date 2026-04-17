import java.time.LocalDate;

public class Reservation {

    private String numeroReservation;
    private LocalDate dateReservation;
    private String status;
    private Passager passager;
    private Vol vol;

    public Reservation(String numeroReservation, LocalDate dateReservation, String status, Passager passager, Vol vol) {
        this.numeroReservation = numeroReservation;
        this.dateReservation = dateReservation;
        this.status = status;
        this.passager = passager;
        this.vol = vol;
    }

    public String getNumeroReservation() { return numeroReservation; }
    public LocalDate getDateReservation() { return dateReservation; }
    public String getStatus() { return status; }
    public Passager getPassager() { return passager; }
    public Vol getVol() { return vol; }
    public void setStatus(String status) { this.status = status; }

    public void confirmerReservation() {
        if (this.status.equals("Annulée")) {
            System.out.println("Impossible de confirmer la réservation " + numeroReservation + " : elle est annulée.");
            return;
        }
        this.status = "Confirmée";
        System.out.println("Réservation " + numeroReservation + " confirmée.");
    }

    public void annulerReservation() {
        if (this.status.equals("Annulée")) {
            System.out.println("La réservation " + numeroReservation + " est déjà annulée.");
            return;
        }
        this.status = "Annulée";
        System.out.println("Réservation " + numeroReservation + " annulée.");
    }

    public String obtenirInfos() {
        return "Réservation : " + numeroReservation
                + " | Passager : " + passager.getNom()
                + " | Vol : " + vol.getNumeroVol()
                + " | Status : " + status
                + " | Date : " + dateReservation;
    }
}