public class Vehiculo {
    double capacidadMaxima;
    double capacidadActual;
    double limiteOptimo = 0.90;

    public Vehiculo(double capacidadMaxima, double capacidadActual) {
        this.capacidadMaxima = capacidadMaxima;
        this.capacidadActual = capacidadActual;
    }

    public String recargaGasolina() {
        double espacio = capacidadMaxima - capacidadActual;

        if (espacio >= 50) {
            capacidadActual += 50;

            if (capacidadActual > capacidadMaxima * limiteOptimo) {
                return "Recarga 50 Total: " + capacidadActual + "Supero el límite optimo";
            } else {
                return "Recarga 50 Total: " + capacidadActual;
            }

        } else if (espacio > 0) {
            capacidadActual = capacidadMaxima;

            if (capacidadActual > capacidadMaxima * limiteOptimo) {
                return "Recarga " + espacio + "Supero el límite optimo";
            } else {
                return "Recarga " + espacio + "Tanque lleno";
            }

        } else {
            return "Tanque lleno";
        }
    }

    public String mostrarEstado() {
        return capacidadActual + "/" + capacidadMaxima + "L";
    }
}