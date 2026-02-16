import javax.swing.*;

public class BinaryToDecimal {

    static void main() {
        String binario = JOptionPane.showInputDialog("Ingrese el numero binario");
        int contador = 0;
        int valorDecimal = 0;
        while (contador!=binario.length()) {
            if (binario.charAt(binario.length()-1-contador)=='1'){
                valorDecimal = valorDecimal + (int)Math.pow(2, contador);
            }
            contador ++;
        }
        JOptionPane.showMessageDialog(null, valorDecimal);
    }
}
