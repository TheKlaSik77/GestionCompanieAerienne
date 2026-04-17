import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Personne> personnes = new ArrayList<>();
        ArrayList<Vol> vols = new ArrayList<>();
        ArrayList<Avion> avions = new ArrayList<>();
        ArrayList<Aeroport> aeroports = new ArrayList<>();
        ArrayList<Reservation> reservations = new ArrayList<>();

        Passager passager1 = new Passager(1, "Kylian", "12 rue de Paris", "0618748985", "FR123456");
        Passager passager2 = new Passager(2, "Lucas", "34 avenue Montaigne", "0618747985", "FR789012");
        Passager passager3 = new Passager(3, "Alistair", "56 boulevard Haussmann", "0618748285", "UK345678");
        personnes.add(passager1);
        personnes.add(passager2);
        personnes.add(passager3);

        Pilote pilote1 = new Pilote(4, "Maurice", "78 rue du Capitaine", "0618758985", 1, LocalDate.of(2020, 1, 15), "PIL-001", 3500);
        Pilote pilote2 = new Pilote(5, "Patrick", "90 rue des Aviateurs", "0618475985", 2, LocalDate.of(2018, 8, 7), "PIL-002", 7200);
        personnes.add(pilote1);
        personnes.add(pilote2);

        PersonnelCabine personnel1 = new PersonnelCabine(6, "Jade", "11 rue du Personnel", "0617475985", 3, LocalDate.of(2023, 9, 4), "Cheffe de cabine");
        PersonnelCabine personnel2 = new PersonnelCabine(7, "Jérôme", "22 rue de l'Équipage", "0617485985", 4, LocalDate.of(2024, 2, 1), "Steward");
        PersonnelCabine personnel3 = new PersonnelCabine(8, "Sophie", "33 rue des Hôtesses", "0617495985", 5, LocalDate.of(2022, 5, 10), "Hôtesse");
        personnes.add(personnel1);
        personnes.add(personnel2);
        personnes.add(personnel3);

        System.out.println("------------- LISTE DES PERSONNES -------------");
        for (Personne p : personnes) {
            System.out.println(p.obtenirInfos());
            if (p instanceof Employe) {
                System.out.println("Role : " + ((Employe) p).obtenirRole());
            }
            System.out.println("------------------------------------------");
        }

        Aeroport cdg = new Aeroport("Charles de Gaulle", "Paris", "Principal aéroport parisien");
        Aeroport jfk = new Aeroport("JFK", "New York", "Aéroport international de New York");
        Aeroport heathrow = new Aeroport("Heathrow", "Londres", "Principal aéroport londonien");
        aeroports.add(cdg);
        aeroports.add(jfk);
        aeroports.add(heathrow);

        Avion avion1 = new Avion("F-GKXA", "Airbus A320", 180);
        Avion avion2 = new Avion("F-GSPA", "Boeing 777", 380);
        Avion avion3 = new Avion("G-BNLY", "Airbus A350", 300);
        avions.add(avion1);
        avions.add(avion2);
        avions.add(avion3);

        Vol vol1 = new Vol("France", "États-Unis", LocalDate.of(2025, 6, 15), LocalDate.of(2025, 6, 15), "Programmé", avion2, cdg, jfk, "AF001");
        Vol vol2 = new Vol("France", "Royaume-Uni", LocalDate.of(2025, 6, 16), LocalDate.of(2025, 6, 16), "Programmé", avion1, cdg, heathrow, "AF200");
        Vol vol3 = new Vol("Royaume-Uni", "États-Unis", LocalDate.of(2025, 7, 1), LocalDate.of(2025, 7, 1), "Programmé", avion3, heathrow, jfk, "BA050");
        vols.add(vol1);
        vols.add(vol2);
        vols.add(vol3);

        System.out.println("\n------------- AFFECTATION ÉQUIPAGES -------------");
        vol1.setPilote(pilote1);
        vol1.ajouterMembreEquipage(personnel1);
        vol1.ajouterMembreEquipage(personnel2);
        System.out.println("Vol AF001 : Pilote Maurice + Jade & Jérôme affectés");

        vol2.setPilote(pilote2);
        vol2.ajouterMembreEquipage(personnel3);
        System.out.println("Vol AF200 : Pilote Patrick + Sophie affectée");

        vol3.setPilote(pilote1);
        vol3.ajouterMembreEquipage(personnel1);
        vol3.ajouterMembreEquipage(personnel3);
        System.out.println("Vol BA050 : Pilote Maurice + Jade & Sophie affectées");

        System.out.println("\n------------- RÉSERVATIONS -------------");
        Reservation res1 = new Reservation("RES-001", LocalDate.now(), "Confirmée", passager1, vol1);
        Reservation res2 = new Reservation("RES-002", LocalDate.now(), "Confirmée", passager2, vol1);
        Reservation res3 = new Reservation("RES-003", LocalDate.now(), "Confirmée", passager3, vol2);
        Reservation res4 = new Reservation("RES-004", LocalDate.now(), "En attente", passager1, vol3);
        reservations.add(res1);
        reservations.add(res2);
        reservations.add(res3);
        reservations.add(res4);

        System.out.println("RES-001 : Kylian -> AF001 (Paris->New York) - Confirmée");
        System.out.println("RES-002 : Lucas -> AF001 (Paris->New York) - Confirmée");
        System.out.println("RES-003 : Alistair -> AF200 (Paris->Londres) - Confirmée");
        System.out.println("RES-004 : Kylian -> BA050 (Londres->New York) - En attente");

        System.out.println("\n------------- EXPORT FICHIERS -------------");
        GestionFichiers.exporterVols(vols, "csv/vols.csv");
        GestionFichiers.exporterReservations(reservations, "reservations.csv");

        System.out.println("\n------------- IMPORT FICHIERS -------------");
        ArrayList<Vol> volsImportes = GestionFichiers.importerVols("csv/vols.csv");
        System.out.println(volsImportes.size() + " vol(s) importé(s) depuis csv/vols.csv");

        System.out.println("\n------------- ANNULATION VOL -------------");
        vol2.annulerVol();
        System.out.println("Vol AF200 annulé");

        System.out.println("\n------------- CHANGEMENT AVION -------------");
        vol1.setAvion(avion3);
        System.out.println("Vol AF001 : avion changé pour Airbus A350");

        System.out.println("\n------------- RÉCAPITULATIF -------------");
        System.out.println("Nombre de personnes : " + personnes.size());
        System.out.println("Nombre de vols : " + vols.size());
        System.out.println("Nombre d'avions : " + avions.size());
        System.out.println("Nombre de réservations : " + reservations.size());
    }
}
