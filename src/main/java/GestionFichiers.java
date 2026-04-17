import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class GestionFichiers {

    public static void exporterVols(ArrayList<Vol> vols, String chemin) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(chemin))) {
            writer.write("numeroVol|paysOrigine|paysDestination|dateDepart|dateArrivee|etat");
            writer.newLine();
            for (Vol v : vols) {
                writer.write(v.getNumeroVol() + "|"
                        + v.getPaysOrigine() + "|"
                        + v.getPaysDestination() + "|"
                        + v.getDateHeureDepart() + "|"
                        + v.getDateHeureArrivee() + "|"
                        + v.getEtat());
                writer.newLine();
            }
            System.out.println("Vols exportés vers : " + chemin);
        } catch (IOException e) {
            System.err.println("Erreur export vols : " + e.getMessage());
        }
    }

    public static ArrayList<Vol> importerVols(String chemin) {
        ArrayList<Vol> vols = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(chemin))) {
            String ligne;
            reader.readLine();
            while ((ligne = reader.readLine()) != null) {
                String[] parts = ligne.split("\\|");
                if (parts.length < 6) continue;
                Vol v = new Vol(
                        parts[1], parts[2],
                        LocalDate.parse(parts[3]),
                        LocalDate.parse(parts[4]),
                        parts[5],
                        null, null, null,
                        parts[0]
                );
                vols.add(v);
            }
            System.out.println("Vols importés depuis : " + chemin);
        } catch (IOException e) {
            System.err.println("Erreur import vols : " + e.getMessage());
        }
        return vols;
    }

    public static void exporterReservations(ArrayList<Reservation> reservations, String chemin) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(chemin))) {
            writer.write("numeroReservation|dateReservation|status|passeportPassager|nomPassager|numeroVol");
            writer.newLine();
            for (Reservation r : reservations) {
                writer.write(r.getNumeroReservation() + "|"
                        + r.getDateReservation() + "|"
                        + r.getStatus() + "|"
                        + r.getPassager().getIdPasseport() + "|"
                        + r.getPassager().getNom() + "|"
                        + r.getVol().getNumeroVol());
                writer.newLine();
            }
            System.out.println("Réservations exportées vers : " + chemin);
        } catch (IOException e) {
            System.err.println("Erreur export réservations : " + e.getMessage());
        }
    }
}
