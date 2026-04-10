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

}
