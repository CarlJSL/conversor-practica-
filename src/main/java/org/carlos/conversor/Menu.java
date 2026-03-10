package org.carlos.conversor;

import java.util.Scanner;

public class Menu {

    private final Scanner teclado = new Scanner(System.in);
    private final ConsultaMoneda consulta = new ConsultaMoneda();

    public void mostrar() {
        int opcion = 0;

        while (opcion != 7) {
            System.out.println("""
                    
                    ****************************************
                    Sea bienvenido/a al Conversor de Moneda
                    
                    1) Dólar =>> Peso mexicano
                    2) Peso mexicano =>> Dólar
                    3) Euro =>> Peso mexicano
                    4) Peso mexicano =>> Euro
                    5) Dólar =>> Euro
                    6) Euro =>> Dólar
                    7) Salir
                    
                    Elija una opción válida:
                    ****************************************
                    """);

            try {
                opcion = Integer.parseInt(teclado.nextLine());

                switch (opcion) {
                    case 1 -> convertir("USD", "MXN");
                    case 2 -> convertir("MXN", "USD");
                    case 3 -> convertir("EUR", "MXN");
                    case 4 -> convertir("MXN", "EUR");
                    case 5 -> convertir("USD", "EUR");
                    case 6 -> convertir("EUR", "USD");
                    case 7 -> System.out.println("Saliendo del programa...");
                    default -> System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un número.");
            }
        }
    }

    private void convertir(String base, String destino) {
        try {
            System.out.print("Ingresa la cantidad que deseas convertir: ");
            double cantidad = Double.parseDouble(teclado.nextLine());

            if (cantidad < 0) {
                System.out.println("No puedes convertir cantidades negativas.");
                return;
            }

            double tasa = consulta.obtenerTasa(base, destino);
            double resultado = cantidad * tasa;

            System.out.printf("El valor de %.2f [%s] corresponde a %.2f [%s]%n",
                    cantidad, base, resultado, destino);

        } catch (NumberFormatException e) {
            System.out.println("Cantidad inválida.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
