import atributoStatic.Classroom;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        JOptionPane.showMessageDialog(null, "Bienvenido a mi programa");

        String nombreEstudiante = JOptionPane.showInputDialog("Ingrese el nombre del estudiante:");

        // CREAMOS UNA INSTANCIA
        Classroom salon = new Classroom(nombreEstudiante);

        Classroom.getNombreUniversidad();

        //SETTEAR UN ATRIBUTO ESTATICO
        Classroom.setNombreUniversidad("UNIESPINAL");

        JOptionPane.showMessageDialog(
                null,
                "Nombre del estudiante: " +
                        salon.getNombreEstudiante() +
                        "\n Nombre de la universidad: " +
                        Classroom.getNombreUniversidad()
        );


    }
}