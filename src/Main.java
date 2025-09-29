public class Main {

    public static void main(String[] args) {

        byte edad = 25;
        System.out.println("byte edad =" + edad);


        short anio = 2025;
        System.out.println("short año= " + anio);

        int poblacionciudad = 1500000;
        System.out.println("int poblacion ciudad = + poblacionciudad ");

        long poblacionMundial = 23390000;
        System.out.println("long poblacion mundial" + poblacionMundial);


        float precio = 99.99f;
        System.out.println("float precitotal " + precio);

        double pi = 3.1416;
        System.out.println("double pi " + pi);

        char inicial = 'C';
        System.out.println("char inicial = " + inicial);

        boolean esJabaGenial = true;
        System.out.println("boolean es java genial" + esJabaGenial);

        int suma = edad + anio;
        System.out.println("\nOperación Suma : edad + anio" + suma);

        int resta = anio - edad;
        System.out.println("\nOperación Resta : anio - edad" + resta);

        double multiplicacion = pi * 2;
        System.out.println("\n Multiplicación pi* 2= " + multiplicacion);

        boolean comparacion = poblacionciudad > 1000;
        System.out.println("\nLa poblacion de la ciudad es mayor a 1000" + comparacion);

        int precioentero = (int) precio;
        System.out.println("\n Casting  float > int precioentero " + precioentero);

    }


}