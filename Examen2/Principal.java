public class Principal {

    public static void main(String[] args) {

        GestorReservas gestor = new GestorReservas(4);

        SalaTradicional s1 = new SalaTradicional("007", "The Mazze Runner", 15000, 140);
        SalaTradicional s2 = new SalaTradicional("008", "The MAzze Runner 2", 18000, 150);

        Sala3D d1 = new Sala3D("009", "Avatar", 20000, 5000);
        Sala3D d2 = new Sala3D("010", "Avatar 2", 18000, 4000);

        gestor.agregarReserva(s1);
        gestor.agregarReserva(s2);
        gestor.agregarReserva(d1);
        gestor.agregarReserva(d2);

        double totalGeneral = 0;

        for (int i = 0; i < gestor.getContador(); i++) {
            Reserva r = gestor.getReservas()[i];
            System.out.println("======DETALLES======");
            System.out.println(r.obtenerDetalles());
            System.out.println("====================");
            totalGeneral += r.calcularCostoTotal();
        }

        System.out.println("======PRECIO TOTAL======");
        System.out.println("TOTAL GENERAL: " + totalGeneral);
    }
}
