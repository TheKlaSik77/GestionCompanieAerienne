import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.time.LocalDate;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class CompagnieAerienneTest {

    private Pilote pilote;
    private PersonnelCabine personnelCabine;
    private Passager passager;
    private Avion avion;
    private Aeroport aeroport1;
    private Aeroport aeroport2;
    private Vol vol;
    private Reservation reservation;

    @BeforeEach
    void setUp() {
        pilote = new Pilote(1, "Maurice", "Paris", "0600000001", 1, LocalDate.of(2020, 1, 1), "PIL-001", 3500);
        personnelCabine = new PersonnelCabine(2, "Jade", "Lyon", "0600000002", 2, LocalDate.of(2023, 5, 1), "Cheffe de cabine");
        passager = new Passager(3, "Kylian", "Paris", "0600000003", "FR123456");
        avion = new Avion("F-GKXA", "Airbus A320", 180);
        aeroport1 = new Aeroport("CDG", "Paris", "Aéroport principal");
        aeroport2 = new Aeroport("JFK", "New York", "Aéroport international");
        vol = new Vol("France", "États-Unis", LocalDate.of(2025, 6, 15), LocalDate.of(2025, 6, 15), "Programmé", avion, aeroport1, aeroport2, "AF001");
        reservation = new Reservation("RES-001", LocalDate.now(), "En attente", passager, vol);
    }

    @Test
    void testPiloteObtenirRole() {
        assertEquals("Pilote", pilote.obtenirRole());
    }

    @Test
    void testPersonnelCabineObtenirRole() {
        assertEquals("Personnel de cabine", personnelCabine.obtenirRole());
    }

    @Test
    void testPassagerObtenirInfosContientPasseport() {
        assertTrue(passager.obtenirInfos().contains("FR123456"));
    }

    @Test
    void testVolAnnulation() {
        vol.annulerVol();
        assertEquals("Annulé", vol.getEtat());
    }

    @Test
    void testVolEtatInitial() {
        assertEquals("Programmé", vol.getEtat());
    }

    @Test
    void testVolNumero() {
        assertEquals("AF001", vol.getNumeroVol());
    }

    @Test
    void testReservationStatusInitial() {
        assertEquals("En attente", reservation.getStatus());
    }

    @Test
    void testConfirmerReservation() {
        reservation.confirmerReservation();
        assertEquals("Confirmée", reservation.getStatus());
    }

    @Test
    void testAnnulerReservation() {
        reservation.annulerReservation();
        assertEquals("Annulée", reservation.getStatus());
    }

    @Test
    void testConfirmerReservationDejaAnnulee() {
        reservation.annulerReservation();
        reservation.confirmerReservation();
        assertEquals("Annulée", reservation.getStatus());
    }

    @Test
    void testAnnulerReservationDejaAnnulee() {
        reservation.annulerReservation();
        reservation.annulerReservation();
        assertEquals("Annulée", reservation.getStatus());
    }

    @Test
    void testGestionFichiersExportImportVols() {
        ArrayList<Vol> vols = new ArrayList<>();
        vols.add(vol);
        String chemin = "test_vols.csv";
        GestionFichiers.exporterVols(vols, chemin);
        ArrayList<Vol> volsImportes = GestionFichiers.importerVols(chemin);
        assertFalse(volsImportes.isEmpty());
        assertEquals("AF001", volsImportes.get(0).getNumeroVol());
        assertEquals("Programmé", volsImportes.get(0).getEtat());
    }
}