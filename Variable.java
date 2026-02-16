public class Variable {
    public static void main(String[] args){
        String mensaje = "Hola mundo!";
        int edad = 20;
        byte telefono = 50;
        short cantidadEstudiantes = 50;
        long diasMes = 30;
        double peso = 80.7;
        float pesoJuan = (float)70.5;
        boolean isAlive = false;
        char genero = 67;

        System.out.println("Suma: "+(cantidadEstudiantes+edad));
        System.out.println("Resta: "+(cantidadEstudiantes-edad));
        System.out.println("Multiplicación: "+(cantidadEstudiantes*edad));
        System.out.println("División: "+((double)cantidadEstudiantes/(double) edad));
        System.out.println("División: "+(cantidadEstudiantes%edad));
        System.out.println("Potencia: "+ (Math.pow(2,5)));
        System.out.println("Raiz 2: "+ (int)Math.sqrt(4));
        System.out.println("Raiz 3: "+ Math.cbrt(4));
        System.out.println("PI: "+ Math.PI);

        if (!(cantidadEstudiantes==telefono)){

        }


    }
}
