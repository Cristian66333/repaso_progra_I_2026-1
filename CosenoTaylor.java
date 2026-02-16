import javax.swing.*;

public class CosenoTaylor {

    static void main() {
        double x = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el valor de x"));
        double coseno = 0;

        for (int n = 0; n <= 5; n++) {
            double numerador = Math.pow(-1, n);

            double denominador = 1;

            for (int i = 1; i <= 2*n; i++) {
                denominador *= i;
            }
            double multiplicacion = Math.pow(x, 2*n);

            coseno = coseno + (numerador / denominador) * multiplicacion;

        }

        JOptionPane.showMessageDialog(null, "El resultado de la operación es: "+coseno);
    }
}
