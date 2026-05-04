public class Estudiante extends Persona {
    private String carrera;
    private int matricula;

    public Estudiante(String nombre, int edad, String carrera, int matricula) {

        super(nombre, edad, genero);
        this.carrera = carrera;
        this.matricula = matricula;
    }

    public String getCarrera() {
        return carrera;
    }

    public int getMatricula() {
        return matricula;
    }


    @Override
    public void saludar() {

        super.saludar();
        System.out.println("Soy estudiante de " + carrera);
    }
}
