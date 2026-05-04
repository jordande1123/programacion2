
public class Docente extends Persona {
    private String materia;

    public Docente(String nombre, int edad, String materia) {
        super(nombre, edad);
        this.materia = materia;
    }

    public void dictarClase() {
        System.out.println("El profesor " + getNombre() + " está dictando la clase de " + materia + ".");
    }
}
