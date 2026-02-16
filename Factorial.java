import javax.swing.*;

public class Factorial {

    public static void main(String args[]){
        int numeroFactorial = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero para calcular el factorial"));

        int resultadoFactorial = 1;
        for (int i = numeroFactorial; i>0; i--){
            resultadoFactorial = resultadoFactorial*i;
        }

        JOptionPane.showMessageDialog(null, "El factorial de "+ numeroFactorial +" es "+resultadoFactorial );

    }
}
