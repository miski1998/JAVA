import java.util.Scanner;

public class dolarConverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean valid=true;
        boolean opcion = true;
        double soles=0.0;
        int monedas=0;

        while (valid){
            System.out.println("========= MENU =========");
            System.out.print("Ingres monto en soles: ");
            if(!sc.hasNextDouble()){
                System.out.print("Monto invalido, intentalo otra vez: ");
                sc.next();
            }
            else{
                soles = sc.nextDouble();
                valid = false;
            }
        }



        while (opcion){

            //System.out.println("\n=== OPCIONES ===");

            //monedas = sc.nextInt();
            while (true) {
                System.out.println("\n=== OPCIONES ===");
                System.out.println("1 (DÓLARES) / 2 (EUROS) / 3 (YENES) / 4 (RUBLOS), 5(CALCULADORA)");

                if (!sc.hasNextInt()) {
                    System.out.println("❌ Debes ingresar un número entero.");
                    sc.next(); // Avanzamos para evitar bucle infinito :contentReference[oaicite:0]{index=0}
                    continue;
                }

                monedas = sc.nextInt();

                if (monedas < 1 || monedas > 5) {
                    System.out.println("❌ Opción inválida. Solo 1, 2, 3 , 4 o 5.");
                    continue;
                }
                break;
            }
            switch (monedas){
                case 1:
                    System.out.println("Soles a dolares : "+ soles * 3.55);
                    break;
                case 2:
                    System.out.println("Soles a Euros: "+ soles * 4.1);
                    break;
                case 3:
                    System.out.println("Soles a Yenes: "+ soles * 41.76);
                    break;
                case 4:
                    System.out.println("Soles a Rublos: "+ soles * 22.54);
                    break;
                case 5:
                    System.out.println("====== CALCULALDORA =========");
                    System.out.print("Ingresa el priemr numero: ");
                    int var2 = sc.nextInt();
                    System.out.print("Ingresa el segundo numero: ");
                    int var3 = sc.nextInt();
                    System.out.print("Ingrese la operacion (1)+ (2)- (3)* (4)/: ");
                    int var4 = sc.nextInt();
                    switch (var4) {
                        case 1:
                            System.out.println(var2 + var3);
                            break;
                        case 2:
                            System.out.println(var2 - var3);
                            break;
                        case 3:
                            System.out.println(var2 * var3);
                            break;
                        case 4:
                            if (var3 == 0) {
                                System.out.println("Nose puede dividir por cero");
                            } else {
                                String var5 = var2 / var3 >= 0 ? "Positivo" : "Negativo";
                                System.out.println(var2 / var3);
                                System.out.println(var5);
                            }
                            break;
                        default:
                            System.out.println("No seleccionaste una opcion correcta");
                    }

            }

            opcion=false;
        }
        sc.close();
    }
}
