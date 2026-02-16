import javax.swing.*;

public class Indicativo {

    public static void main (String[] args){
        String numeroTelefono = JOptionPane.showInputDialog("Ingrese el numero de telefono");
        String indicativo = numeroTelefono.substring(0,3);
        JOptionPane.showMessageDialog(null,
                "El indicativo es de " +
                (indicativo.equals("+57")?"Colombia":"Venezuela"));

    }
}
