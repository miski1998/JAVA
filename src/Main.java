import feature.Car;

import java.util.Scanner;

public class Main {
    // This is the main driver method.
    public static void main(String[] args) {
        // This is the standard print statement
        System.out.println("Welcome to ScalerTopics");
        //Este objeto es una instancia de la clase Car
        Car lamborghini = new Car();
        lamborghini.acelerate();
        lamborghini.stop();
        Car toyota = new Car("Yellow","Toyota","Pickup");


        System.out.println(toyota.distancia(4,50));


        // Variables

        int nummero = 1500;
        int numer2 = 500;

        Integer numero3 = 300;
        double nroDecimal= 2.14;



        String[] cadena = new String[10];
        String[] cadena1 = {"Hola","Arturo","Jara"};

        //Calculadora

        Scanner scanner = new Scanner(System.in);

        System.out.println("SUMA");
        System.out.println("nro 1: ");
        int nro1 = scanner.nextInt();

        System.out.println("nro 2: ");
        int nro2 = scanner.nextInt();

        System.out.println(nro1+nro2);

        System.out.println("RESTA");
        System.out.println("nro 1: ");
        nro1 = scanner.nextInt();

        System.out.println("nro 2: ");
        nro2 = scanner.nextInt();

        System.out.println(nro1-nro2);

        System.out.println("Multiplicacion");
        System.out.println("nro 1: ");
        nro1 = scanner.nextInt();

        System.out.println("nro 2: ");
        nro2 = scanner.nextInt();

        System.out.println(nro1*nro2);

        System.out.println("Division");
        System.out.println("nro 1: ");
        nro1 = scanner.nextInt();

        System.out.println("nro 2: ");
        nro2 = scanner.nextInt();

        System.out.println(nro1/nro2);

        scanner.close();
    }
    
}