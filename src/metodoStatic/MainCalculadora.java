package metodoStatic;

import javax.swing.*;

public class MainCalculadora {
    public static void main(String[] args) {

        int opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "Ingrese la opcion"+
                        "\n1. Suma" +
                        "\n2. Resta" +
                        "\n3. Multiplicacion"+
                        "\n4. Dividir"
        ));

        int numero1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero 1"));
        int numero2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero 2"));

        switch (opcion){
            case 1:
                int suma = Calculadora.sumar(numero1, numero2);
                JOptionPane.showMessageDialog(null, "la suma de los dos numeros es: " + suma);
                break;
            case 2:
                int resta = Calculadora.restar(numero1, numero2);
                JOptionPane.showMessageDialog(null, "la resta de los dos numeros es: " + resta);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opcion Invalida");
                break;
        }




    }
}
