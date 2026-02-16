import javax.swing.*;

public class NumeroPar {

    public static void main(String args[]){
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero"));

        JOptionPane.showMessageDialog(null, "El numero es "+
                (numero%2==0 ? "par":"impar"));
    }
}
