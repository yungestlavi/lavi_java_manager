public class Furgone extends Veicolo {
    private double capacitaCaricoKg;

    public Furgone(String targa, String marca, int annoImmatricolazione, double prezzoGiornaliero, double capacitaCaricoKg) {
        super(targa, marca, annoImmatricolazione, prezzoGiornaliero);
        this.capacitaCaricoKg = capacitaCaricoKg;
    }
    @Override
    public double calcolaCostoNoleggio(int giorni) {
        double costoBase = super.calcolaCostoNoleggio(giorni);
        return costoBase + (0.05 * capacitaCaricoKg);
    }
    
}
