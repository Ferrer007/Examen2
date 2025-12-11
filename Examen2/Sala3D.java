public class Sala3D extends Reserva {

    private double valorLentes;

    public Sala3D(String codigo, String nombrePelicula, double costoBase, double valorLentes) {
        super(codigo, nombrePelicula, costoBase);
        setCostoBase(costoBase + valorLentes);
        this.valorLentes = valorLentes;
    }

    public double getValorLentes() {
        return valorLentes;
    }

    @Override
    public double calcularCostoTotal() {
        return getCostoBase() + valorLentes;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " |Valor Lentes: " + valorLentes + " Pesos. ";
    }

}
