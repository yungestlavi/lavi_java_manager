public class Auto extends Veicolo{
    private int numeroPosti;

    public Auto(String targa, String marca, int annoImmatricolazione, double prezzoGiornaliero, int numeroPosti) {
        super(targa, marca, annoImmatricolazione, prezzoGiornaliero);
        this.numeroPosti = numeroPosti;
    }

    @Override
    public double calcolaCostoNoleggio(int giorni) {
        double costoBase = super.calcolaCostoNoleggio(giorni);
        if (numeroPosti > 5) {
            costoBase *= 10; 
        }
        return costoBase;
    }
}
