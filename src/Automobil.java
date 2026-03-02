public class Automobil extends Vozilo {

    int brojVrata;

    public Automobil(String marka, int brzina, int brojVrata) {
        super(marka, brzina);
        this.brojVrata = brojVrata;
    }

    public void setBrojVrata(int brojVrata) {
        this.brojVrata = brojVrata;
    }

    public int getBrojVrata() {
        return this.brojVrata;
    }


    @Override
    public String prikaziPodatke() {
        return "Marka automibila: " + getMarka() +"\nBrzina automibila: "+getBrzina()+"\nBroj vrata: "+this.brojVrata;
    }
}
