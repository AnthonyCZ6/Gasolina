public class Main {
    public static void main(String[] args) {
        Vehiculo v = new Vehiculo(100, 30);

        System.out.println(v.mostrarEstado());

        System.out.println(v.recargaGasolina());
        System.out.println(v.mostrarEstado());

        System.out.println(v.recargaGasolina());
        System.out.println(v.mostrarEstado());

        System.out.println(v.recargaGasolina());
    }
}