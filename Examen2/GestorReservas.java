public class GestorReservas {

    private Reserva[] reservas;
    private int contador;

    public GestorReservas(int capacidad) {
        reservas = new Reserva[capacidad];
        contador = 0;
    }

    public void agregarReserva(Reserva r) {
        if (contador < reservas.length) {
            reservas[contador] = r;
            contador++;
        }
    }

    public Reserva[] getReservas() {
        return reservas;
    }

    public int getContador() {
        return contador;
    }
}
