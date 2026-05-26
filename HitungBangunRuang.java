import java.util.Scanner;

// Superclass
class BangunRuang {
    protected double hasil;

    public double getHasil() {
        return hasil;
    }

    public void setHasil(double hasil) {
        this.hasil = hasil;
    }

    public double volume() {
        return 0;
    }
}

// Subclass Balok
class Balok extends BangunRuang {
    private double panjang, lebar, tinggi;

    public double getPanjang() { return panjang; }
    public void setPanjang(double panjang) { this.panjang = panjang; }

    public double getLebar() { return lebar; }
    public void setLebar(double lebar) { this.lebar = lebar; }

    public double getTinggi() { return tinggi; }
    public void setTinggi(double tinggi) { this.tinggi = tinggi; }

    @Override
    public double volume() {
        hasil = panjang * lebar * tinggi;
        return hasil;
    }
}

// Subclass Kubus
class Kubus extends BangunRuang {
    private double sisi;

    public double getSisi() { return sisi; }
    public void setSisi(double sisi) { this.sisi = sisi; }

    @Override
    public double volume() {
        hasil = sisi * sisi * sisi;
        return hasil;
    }
}

// Subclass Tabung
class Tabung extends BangunRuang {
    private double r, tinggi;

    public double getR() { return r; }
    public void setR(double r) { this.r = r; }

    public double getTinggi() { return tinggi; }
    public void setTinggi(double tinggi) { this.tinggi = tinggi; }

    @Override
    public double volume() {
        hasil = Math.PI * r * r * tinggi;
        return hasil;
    }
}

// Subclass Kerucut
class Kerucut extends BangunRuang {
    private double r, tinggi;

    public double getR() { return r; }
    public void setR(double r) { this.r = r; }

    public double getTinggi() { return tinggi; }
    public void setTinggi(double tinggi) { this.tinggi = tinggi; }

    @Override
    public double volume() {
        hasil = (1.0/3.0) * Math.PI * r * r * tinggi;
        return hasil;
    }
}

// Class Main
public class HitungBangunRuang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Balok");
            System.out.println("2. Kubus");
            System.out.println("3. Tabung");
            System.out.println("4. Kerucut");
            System.out.println("5. Selesai");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    Balok balok = new Balok();
                    System.out.print("Panjang: ");
                    balok.setPanjang(input.nextDouble());
                    System.out.print("Lebar: ");
                    balok.setLebar(input.nextDouble());
                    System.out.print("Tinggi: ");
                    balok.setTinggi(input.nextDouble());

                    System.out.println("Volume Balok: " + balok.volume());
                    break;

                case 2:
                    Kubus kubus = new Kubus();
                    System.out.print("Sisi: ");
                    kubus.setSisi(input.nextDouble());

                    System.out.println("Volume Kubus: " + kubus.volume());
                    break;

                case 3:
                    Tabung tabung = new Tabung();
                    System.out.print("Jari-jari: ");
                    tabung.setR(input.nextDouble());
                    System.out.print("Tinggi: ");
                    tabung.setTinggi(input.nextDouble());

                    System.out.println("Volume Tabung: " + tabung.volume());
                    break;

                case 4:
                    Kerucut kerucut = new Kerucut();
                    System.out.print("Jari-jari: ");
                    kerucut.setR(input.nextDouble());
                    System.out.print("Tinggi: ");
                    kerucut.setTinggi(input.nextDouble());

                    System.out.println("Volume Kerucut: " + kerucut.volume());
                    break;

                case 5:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);

        input.close();
    }
}