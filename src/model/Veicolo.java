public class Veicolo{
    private String targa;
    private String marca;
    private int annoImmatricolazione;
    private double prezzoGiornaliero;

    public Veicolo(String targa, String marca, int annoImmatricolazione, double prezzoGiornaliero) {
        this.targa = targa;
        this.marca = marca;
        this.annoImmatricolazione = annoImmatricolazione;
        this.prezzoGiornaliero = prezzoGiornaliero;
    }

    public String getTarga() {
        return targa;
    }

    public String getMarca() {
        return marca;
    }

    public int getAnnoImmatricolazione() {
        return annoImmatricolazione;
    }

    public double getPrezzoGiornaliero() {
        return prezzoGiornaliero;
    }
    @Override
    public String toString() {
        return "Veicolo{" +
                "targa='" + targa + '\'' +
                ", marca='" + marca + '\'' +
                ", annoImmatricolazione=" + annoImmatricolazione +
                ", prezzoGiornaliero=" + prezzoGiornaliero +
                '}';
    }
    public double calcolaCostoNoleggio(int giorni) {
        return prezzoGiornaliero * giorni;
    }
}