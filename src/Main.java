import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Vozilo motor1 = new Motocikl("Ducati", 100, "putni");
        Vozilo motor2 = new Motocikl("Aprilia", 75, "sportski");
        Vozilo auto1 = new Automobil("Renault", 50, 5);
        Vozilo auto2 = new Automobil("Peugeot", 65, 3);

        Vozilo[] grupaVozila = new Vozilo[4];

        grupaVozila[0] = motor1;
        grupaVozila[1] = motor2;
        grupaVozila[2] = auto1;
        grupaVozila[3] = auto2;

        Scanner input = new Scanner(System.in);
        for(Vozilo i: grupaVozila) {
            System.out.println("Unesite uvecanje brzine vozila.");
            int uvecanjeBrzine = input.nextInt();
            i.ubrzaj(uvecanjeBrzine);
        }
        input.close();

        for(Vozilo i : grupaVozila) {
            System.out.println(i.prikaziPodatke());
        }
    }
}
