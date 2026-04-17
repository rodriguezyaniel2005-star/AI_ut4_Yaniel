import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Clase encargada de gestionar una colección de objetos Cubo.
 * Permite crear, ordenar y comprobar relaciones entre cubos.
 * 
 * @author TuNombre
 * @version 1.0
 */
public class GestorCubos {

    private ArrayList<Cubo> listaCubos;

    /**
     * Constructor que inicializa la lista de cubos
     */
    public GestorCubos() {
        listaCubos = new ArrayList<>();
    }

    /**
     * Añade un cubo a la lista
     * @param cubo objeto Cubo a añadir
     */
    public void agregarCubo(Cubo cubo) {
        listaCubos.add(cubo);
    }

    /**
     * Inicializa la lista con algunos cubos de ejemplo
     */
    public void inicializarCubos() {
        listaCubos.add(new Cubo(2));
        listaCubos.add(new Cubo(5));
        listaCubos.add(new Cubo(3));
    }

    /**
     * Ordena los cubos de menor a mayor según su volumen
     */
    public void ordenarCubosPorVolumen() {
        Collections.sort(listaCubos, new Comparator<Cubo>() {
            @Override
            public int compare(Cubo c1, Cubo c2) {
                return Float.compare(c1.calcularVolumen(), c2.calcularVolumen());
            }
        });
    }

    /**
     * Comprueba si un cubo cabe dentro de otro
     * @param cubo1 cubo que se quiere introducir
     * @param cubo2 cubo contenedor
     * @return true si cabe, false si no
     */
    public boolean cabeDentro(Cubo cubo1, Cubo cubo2) {
        return cubo1.getLado() < cubo2.getLado();
    }

    /**
     * Muestra por consola todos los cubos con su volumen
     */
    public void mostrarCubos() {
        for (Cubo c : listaCubos) {
            System.out.println("Lado: " + c.getLado() + 
                               " | Volumen: " + c.calcularVolumen());
        }
    }

    /**
     * Devuelve la lista de cubos
     * @return lista de cubos
     */
    public ArrayList<Cubo> getListaCubos() {
        return listaCubos;
    }
}