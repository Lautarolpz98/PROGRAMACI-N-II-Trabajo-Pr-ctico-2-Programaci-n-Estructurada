package ejerciciosii;

import java.util.Scanner;

public class EjerciciosII {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n===== MENÚ DE EJERCICIOS =====");
            System.out.println("1. Verificación de Año Bisiesto");
            System.out.println("2. Mayor de tres números");
            System.out.println("3. Clasificación de Edad");
            System.out.println("4. Calculadora de Descuento");
            System.out.println("5. Suma de números pares (while)");
            System.out.println("6. Contador de positivos, negativos y ceros");
            System.out.println("7. Validación de Nota");
            System.out.println("8. Precio final con impuesto y descuento");
            System.out.println("9. Costo de envío y total de compra");
            System.out.println("10. Actualización de stock");
            System.out.println("11. Descuento especial (global)");
            System.out.println("12. Modificación de un array de precios");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> ejercicio1();
                case 2 -> ejercicio2();
                case 3 -> ejercicio3();
                case 4 -> ejercicio4();
                case 5 -> ejercicio5();
                case 6 -> ejercicio6();
                case 7 -> ejercicio7();
                case 8 -> ejercicio8();
                case 9 -> ejercicio9();
                case 10 -> ejercicio10();
                case 11 -> ejercicio11();
                case 12 -> ejercicio12();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }

    // 1. Año Bisiesto
    public static void ejercicio1() {
        System.out.print("Ingrese un año: ");
        int anio = sc.nextInt();
        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0))
            System.out.println("El año " + anio + " es bisiesto.");
        else
            System.out.println("El año " + anio + " no es bisiesto.");
    }

    // 2. Mayor de tres números
    public static void ejercicio2() {
        System.out.print("Ingrese el primer número: ");
        int n1 = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int n2 = sc.nextInt();
        System.out.print("Ingrese el tercer número: ");
        int n3 = sc.nextInt();

        int mayor = Math.max(n1, Math.max(n2, n3));
        System.out.println("El mayor es: " + mayor);
    }

    // 3. Clasificación de Edad
    public static void ejercicio3() {
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        if (edad < 12) System.out.println("Eres un Niño.");
        else if (edad <= 17) System.out.println("Eres un Adolescente.");
        else if (edad <= 59) System.out.println("Eres un Adulto.");
        else System.out.println("Eres un Adulto mayor.");
    }

    // 4. Calculadora de Descuento
    public static void ejercicio4() {
        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble();
        System.out.print("Ingrese la categoría (A, B o C): ");
        String cat = sc.next();

        double descuento = switch (cat.toUpperCase()) {
            case "A" -> 0.10;
            case "B" -> 0.15;
            case "C" -> 0.20;
            default -> 0;
        };

        double precioFinal = precio - (precio * descuento);
        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Precio final: " + precioFinal);
    }

    // 5. Suma de números pares
    public static void ejercicio5() {
        int sumaPares = 0, num;
        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            num = sc.nextInt();
            if (num % 2 == 0 && num != 0) sumaPares += num;
        } while (num != 0);
        System.out.println("La suma de pares es: " + sumaPares);
    }

    // 6. Contador de positivos, negativos y ceros
    public static void ejercicio6() {
        int positivos = 0, negativos = 0, ceros = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int numero = sc.nextInt();
            if (numero > 0) positivos++;
            else if (numero < 0) negativos++;
            else ceros++;
        }
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
    }

    // 7. Validación de Nota
    public static void ejercicio7() {
        int nota;
        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = sc.nextInt();
            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida.");
            }
        } while (nota < 0 || nota > 10);
        System.out.println("Nota guardada: " + nota);
    }

    // 8. Precio con impuesto y descuento
    public static void ejercicio8() {
        System.out.print("Ingrese el precio base: ");
        double base = sc.nextDouble();
        System.out.print("Ingrese el impuesto %: ");
        double imp = sc.nextDouble();
        System.out.print("Ingrese el descuento %: ");
        double desc = sc.nextDouble();

        double resultado = base + (base * imp / 100) - (base * desc / 100);
        System.out.println("Precio final: " + resultado);
    }

    // 9. Costo de envío y total
    public static void ejercicio9() {
        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble();
        System.out.print("Ingrese el peso en kg: ");
        double peso = sc.nextDouble();
        System.out.print("Ingrese la zona (Nacional/Internacional): ");
        String zona = sc.next();

        double envio = zona.equalsIgnoreCase("Nacional") ? peso * 5 : peso * 10;
        double total = precio + envio;

        System.out.println("Costo de envío: " + envio);
        System.out.println("Total a pagar: " + total);
    }

    // 10. Actualización de stock
    public static void ejercicio10() {
        System.out.print("Ingrese stock actual: ");
        int stock = sc.nextInt();
        System.out.print("Ingrese cantidad vendida: ");
        int vendida = sc.nextInt();
        System.out.print("Ingrese cantidad recibida: ");
        int recibida = sc.nextInt();

        int nuevoStock = stock - vendida + recibida;
        System.out.println("Nuevo stock: " + nuevoStock);
    }

    // 11. Descuento global
    static double descuentoGlobal = 0.10;
    public static void ejercicio11() {
        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble();
        double descuento = precio * descuentoGlobal;
        double finalPrecio = precio - descuento;
        System.out.println("Descuento aplicado: " + descuento);
        System.out.println("Precio final: " + finalPrecio);
    }

    // 12. Modificación de array
    public static void ejercicio12() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        for (double p : precios) System.out.println("Precio: $" + p);

        precios[2] = 129.99; // modificamos uno

        System.out.println("Precios modificados:");
        for (double p : precios) System.out.println("Precio: $" + p);
    }
}
