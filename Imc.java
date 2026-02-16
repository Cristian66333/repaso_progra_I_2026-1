import javax.swing.*;

public class Imc {

    public static void main( String args[]) {
        double peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su peso en kg"));
        double altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su altura en metros"));

        double imc = peso / Math.pow(altura, 2);

        JOptionPane.showMessageDialog(null, "Su IMC es igual a " + imc );

        if ( imc < 20 ) {
            JOptionPane.showMessageDialog(null, "Su peso es bajo");
        } else if ( imc >= 20 && imc < 25 ){
            JOptionPane.showMessageDialog(null, "Su peso es normal");
        } else if ( imc >= 25){
            JOptionPane.showMessageDialog(null, "Su peso es alto");
        }
    }
}
