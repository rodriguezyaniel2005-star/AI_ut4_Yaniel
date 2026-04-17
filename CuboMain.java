public class CuboMain {

    public static void main(String[] args) {

        Cubo c1 = new Cubo(0);
        Cubo c2 = new Cubo(0);
        Cubo c3 = new Cubo(0);

        c1.pedirLado();
        c2.pedirLado();
        c3.pedirLado();

        c1.mostrarArea();
        c1.mostrarVolumen();

        float v1 = c1.calcularVolumen();
        float v2 = c2.calcularVolumen();
        float v3 = c3.calcularVolumen();

        if (v1 > v2 && v1 > v3) {
            System.out.println("El cubo 1 es el mayor");
        } else if (v2 > v3) {
            System.out.println("El cubo 2 es el mayor");
        } else {
            System.out.println("El cubo 3 es el mayor");
        }
    }
}