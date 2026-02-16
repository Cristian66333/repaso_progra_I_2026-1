import javax.swing.*;

public class Menu {
    public static void main(String args[]){
        String menu = """
                1. churrasco
                2. pechuga
                3. pasta
                4. pescado
                """;

        int opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
        switch (opcion) {
            case 1:
                JOptionPane.showMessageDialog(null, "El churrasco vale 30.000 pesos");
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "La pechuga vale 28.000 pesos");
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "La pasta vale 50.000 pesos");
                break;
            case 4:
                JOptionPane.showMessageDialog(null, "El pescado vale 32.000 pesos");
                break;
            default:
                JOptionPane.showMessageDialog(null, "La opcion ingresada no existe");
                break;
        }
    }
}
