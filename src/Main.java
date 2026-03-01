import java.util.Scanner;
public class Main{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int menu;

    while (true) {
        System.out.println("--MENU DE OPCIONES--");
        System.out.println("1 = CALCULADORA BASICA");
        System.out.println("2 = DIAS DE LA SEMANA");
        System.out.println("3 = SALIR");

        System.out.println("\n INGRESE SU OPCION: ");
        menu = scanner.nextInt();

        switch (menu) {

            case 1:
                Calculadora();
                break;

            case 2:
                Semana();
                break;

            case 3:
                System.out.println("CERRANDO PROGRAMA...");
                scanner.close();
                return;

            default:
                System.out.println("ERROR DE OPCION :(");


        }
    }
    }

        static void Semana() {

        int dia;
        Scanner scanner = new Scanner(System.in);
            System.out.println("\n INGRESE EL NUMERO: ");
            dia = scanner.nextInt();

            switch(dia){

                case 1:
                    System.out.println("LUNES");
                break;
                case 2:
                    System.out.println("MARTES");
                break;
                case 3:
                    System.out.println("MIERCOLES");
                break;
                case 4:
                    System.out.println("JUEVES");
                break;
                case 5:
                    System.out.println("VIERNES");
                break;
                case 6:
                    System.out.println("SABADO");
                break;
                case 7:
                    System.out.println("DOMINGO");
                break;
                default:
                    System.out.println("NO EXISTE ESE DIA ;/");
            }
        }

        static void Calculadora() {
            double n1;
            double n2;
            char op;
            double res = 0;
            Scanner scanner = new Scanner(System.in);

            System.out.println("Ingrese primer numero: ");
            n1 = scanner.nextDouble();

            System.out.println("Ingrese operador: (+, -, /, *): ");
            op = scanner.next().charAt(0);

            System.out.println("Ingrese segundo numero: ");
            n2 = scanner.nextDouble();


            switch (op) {

                case '+':
                    res = n1 + n2;
                    System.out.println("La suma es: " + res);

                    break;

                case '-':
                    res = n1 - n2;
                    System.out.println("La resta es: " + res);
                    break;

                case '/':

                    if (n2 == 0) {
                        System.out.println("ERROR DIVISION ENTRE 0");
                    } else {
                        res = n1 / n2;
                        System.out.println("La division es: " + res);
                    }

                    break;

                case '*':
                    res = n1 * n2;
                    System.out.println("La multiplicacion es: " + res);
                    break;
                default:
                    System.out.println("Error");

            }
        }
}