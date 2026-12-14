# -_calculadora_consola_-- :

<img width="1254" height="1254" alt="image" src="https://github.com/user-attachments/assets/1c7e7e33-a52b-4856-a0bc-6f496845e512" />

<img width="1278" height="1079" alt="image" src="https://github.com/user-attachments/assets/be68a901-2229-4beb-b8e3-51afed571d6e" />
    
```

calculadora de consola en Java, utilizando IntelliJ IDEA y Java 21 .

El programa permitirá realizar las cuatro operaciones matemáticas básicas: suma, resta,
multiplicación y división. Tendrá un menú interactivo y validación para evitar divisiones por cero .

1. Estructura del proyecto
Nombre del proyecto: CalculadoraConsola
CalculadoraConsola/
│
├── src/
│   └── Main.java
│
└── README.md

2. Código completo – Main.java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int opcion;
        double numero1;
        double numero2;
        double resultado;

        do {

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

            if (opcion >= 1 && opcion <= 4) {

                System.out.print("Ingrese el primer numero: ");
                numero1 = teclado.nextDouble();

                System.out.print("Ingrese el segundo numero: ");
                numero2 = teclado.nextDouble();

                switch (opcion) {

                    case 1:
                        resultado = numero1 + numero2;
                        System.out.println("Resultado de la suma: "
                                + resultado);
                        break;

                    case 2:
                        resultado = numero1 - numero2;
                        System.out.println("Resultado de la resta: "
                                + resultado);
                        break;

                    case 3:
                        resultado = numero1 * numero2;
                        System.out.println("Resultado de la multiplicacion: "
                                + resultado);
                        break;

                    case 4:

                        if (numero2 != 0) {

                            resultado = numero1 / numero2;

                            System.out.println("Resultado de la division: "
                                    + resultado);

                        } else {

                            System.out.println(
                                    "Error: No se puede dividir entre cero."
                            );
                        }

                        break;
                }

            } else if (opcion == 5) {

                System.out.println("Gracias por utilizar la calculadora.");

            } else {

                System.out.println("Opcion no valida. Intente nuevamente.");
            }

        } while (opcion != 5);

        teclado.close();
    }
}

3. Ejemplo de ejecución
Consola IntelliJ IDEA
Ejemplo

CALCULADORA JAVA

==============================
1. Sumar
2. Restar
3. Multiplicar
4. Dividir
5. Salir
==============================
Seleccione una opcion: 1

Ingrese el primer numero: 20
Ingrese el segundo numero: 10

Resultado de la suma: 30.0

Seleccione una opcion: 5

Gracias por utilizar la calculadora.


4. Conceptos de Java utilizados
Concepto	Aplicación
Scanner	Capturar datos
double	Manejar números decimales
do-while	Repetir el menú
switch	Seleccionar operaciones
if-else	Validar división por cero
System.out.println	Imprimir resultados

5. Configuración en IntelliJ IDEA
  1. Abrir IntelliJ IDEA.
  2. Seleccionar New Project.
  3. Nombre: CalculadoraConsola.
  4. Seleccionar JDK 21.
  5. Crear la clase Main.java.
  6. Copiar el código.
  7. Ejecutar con clic derecho → Run Main.main().
:. . / .  
