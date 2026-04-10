import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    static void main() {
        ArrayList<Personne> personnes = new ArrayList<>();
        ArrayList<Vol> vols = new ArrayList<>();
        ArrayList<Avion> avions= new ArrayList<>();
        ArrayList<Reservation> reservations= new ArrayList<>();

        // Personnes
        Personne passager1 = new Passager(1, "Kylian", "Adresse 1", "0618748985", "1");
        Personne passager2 = new Passager(2, "Lucas", "Adresse 2", "0618747985", "2");
        Personne passager3 = new Passager(3, "Alistair", "Adresse 3", "0618748285", "3");
        personnes.add(passager1);
        personnes.add(passager2);
        personnes.add(passager3);


        Personne pilote1 = new Pilote(4,"Maurice", "adresse 4","0618758985", 1 , LocalDate.of(2025,1,3), "123", 60);
        Personne pilote2 = new Pilote(5,"Patrick", "adresse 5","0618475985", 2 ,LocalDate.of(2021,8,7), "456", 30);
        personnes.add(pilote1);
        personnes.add(pilote2);


        Personne personnel1 = new PersonnelCabine(5,"Jade", "adresse 6","0617475985", 3 ,LocalDate.of(2023,9,4),"Cheffe de cabine");
        Personne personnel2 = new PersonnelCabine(5,"Jerome", "adresse 7","0617475985", 4 ,LocalDate.of(2026,2,1),"Alternant");
        personnes.add(personnel1);
        personnes.add(personnel2);

        // Test personne
        for (Personne personne : personnes){
            System.out.println(personne.obtenirInfos());
            System.out.println("\n\n");
        }






    }
}
