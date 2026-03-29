package atributoStatic;

public class Classroom {

    //ATRIBUTO DE INSTANCIA
    private String nombreEstudiante;

    //ATRIBUTO ESTATICO
    private static String nombreUniversidad = "UNIESPINAL";

    public Classroom(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public static String getNombreUniversidad() {
        return nombreUniversidad;
    }

    public static void setNombreUniversidad(String nombreUniversidad) {
        Classroom.nombreUniversidad = nombreUniversidad;
    }
}
