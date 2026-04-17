import javax.swing.JOptionPane;

/**
 * Clase que representa un cubo
 */
/**
 * Clase que representa un cubo y calcula sus propiedades geométricas.
 */
public class Cubo {

    private float lado;

    /**
     * Construye un cubo con el lado especificado.
     *
     * @param lado longitud del lado del cubo
     */
    public Cubo(float lado) {
        this.lado = lado;
    }

    /**
     * Obtiene la longitud del lado del cubo.
     *
     * @return longitud del lado
     */
    public float getLado() {
        return lado;
    }

    /**
     * Establece una nueva longitud para el lado del cubo.
     *
     * @param lado nueva longitud del lado
     */
    public void setLado(float lado) {
        this.lado = lado;
    }

    /**
     * Calcula el área de la base del cubo.
     *
     * @return área de la base
     */
    public float calcularAreaBase() {
        return lado * lado;
    }

    /**
     * Calcula el volumen del cubo.
     *
     * @return volumen del cubo
     */
    public float calcularVolumen() {
        return lado * lado * lado;
    }

    /**
     * Solicita al usuario la longitud del lado mediante un cuadro de diálogo.
     */
    public void pedirLado() {
        lado = Float.parseFloat(JOptionPane.showInputDialog("Introduce el lado"));
    }

    /**
     * Muestra el área de la base del cubo en un cuadro de diálogo.
     */
    public void mostrarArea() {
        JOptionPane.showMessageDialog(null, "Área base: " + calcularAreaBase());
    }

    /**
     * Muestra el volumen del cubo en un cuadro de diálogo.
     */
    public void mostrarVolumen() {
        JOptionPane.showMessageDialog(null, "Volumen: " + calcularVolumen());
    }
}