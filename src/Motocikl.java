public class Motocikl extends Vozilo{

    public String tip;

    public Motocikl(String marka, int brzina, String tip) {
        super(marka, brzina);
        this.tip = tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public String getTip() {
        return this.tip;
    }

    @Override
    public String prikaziPodatke() {
        return "Marka motocikla: " + getMarka() +"\nBrzina motocikla: "+getBrzina()+"\nBroj vrata: "+this.tip;
    }
}
