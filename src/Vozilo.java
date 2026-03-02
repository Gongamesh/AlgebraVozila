public abstract class Vozilo implements Ubrzanje {

    private String marka;
    private int brzina;

    public Vozilo(String marka, int brzina) {
        this.marka = marka;
        this.brzina = brzina;
    }

    public void setBrzina(int brzina) {
        this.brzina = brzina;
    }

    public int getBrzina() {
        return this.brzina;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getMarka() {
        return this.marka;
    }

    public abstract String prikaziPodatke();

    @Override
    public void ubrzaj(int uvecanjeBrzine) {
        this.brzina += uvecanjeBrzine;
    }
}
