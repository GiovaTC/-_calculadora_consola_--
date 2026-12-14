import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner teclado = new Scanner(System.in);

        int opcion;
        double numero1;
        double numero2;
        double resultado;

        do
        {
            // menu.
            System.out.println("\n==============================");
            System.out.println("      CALCULADORA JAVA");
            System.out.println("==============================");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.println("==============================");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();

            if (opcion >= 1 && opcion <= 4)
            {
                System.out.print("INGRESE el primer numero: ");
                numero1 = teclado.nextDouble();

                System.out.print("INGRESE el segundo numero: ");
                numero2 = teclado.nextDouble();

                switch (opcion)
                {
                    case 1:
                        resultado = numero1 + numero2;
                        System.out.println("RESULTADO de la suma: " + resultado);
                        break;

                    case 2:
                        resultado = numero1 - numero2;
                        System.out.print("RESULTADO de la suma: " + resultado);
                        break;
                    case 3:
                        resultado = numero1 * numero2;
                        System.out.print("RESULTADO de la multiplicacion: " + resultado);
                        break;
                    case 4:

                        if (numero2 != 0)
                        {
                            resultado = numero1 / numero2;
                            System.out.print("RESULTADO de la division: " + resultado);
                        }
                        else
                        {
                            System.out.println(
                                    "Error: No se puede dividir entre cero."
                            );
                        }
                        break;
                }
            } else if (opcion == 5)
            {
                System.out.println("GRACIAS por utilizar la calculadora.");
            } else
            {
                System.out.println("Opcion no valida. Intente nuevamente.");
            }
        } while (opcion != 5);

        teclado.close();
    }
}   