public class Passager extends Personne {

    private String idPasseport;

    public Passager(int identifiant, String nom, String adresse, String contact, String idPasseport) {
        super(identifiant, nom, adresse, contact);
        this.idPasseport = idPasseport;
    }

    public String getIdPasseport() { return idPasseport; }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos()
                + "\nIdentifiant Passeport : " + this.idPasseport;
    }
}
