import javax.swing.*;

public class DecimalToBinary {

    static void main() {
        int decimal = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero decimal"));
        String binario = "";
        int i;
        for (i = decimal; i / 2 >= 1 ; i=i/2) {
            binario = (i%2) + binario;
        }
        binario = i+binario;
        JOptionPane.showMessageDialog(null, binario);
    }
}
