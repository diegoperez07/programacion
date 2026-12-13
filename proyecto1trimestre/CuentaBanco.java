import java.util.Scanner;

public class CuentaBanco {

    // Constante para el límite de operaciones guardadas en el array
    static final int MAX_OPERACIONES = 5;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Variables de diferentes tipos (double, String, int, boolean)
        double saldo = 0.0;
        String[] historial = new String[MAX_OPERACIONES];
        int totalOperaciones = 0;
        int opcion = 0;
        boolean salir = false;

        // Bucle del menú principal
        do {
            mostrarMenu();
            System.out.print("Elige una opción: ");

            // Validación para evitar fallos si no introducen un número
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
            } else {
                System.out.println("Error: Debes introducir un número válido.");
                sc.next(); // Limpiar el buffer
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Cantidad a ingresar: ");
                    if (sc.hasNextDouble()) {
                        double ingreso = sc.nextDouble();
                        if (validarCantidad(ingreso)) {
                            saldo = realizarIngreso(saldo, ingreso);
                            totalOperaciones = guardarOperacion(historial, totalOperaciones, "Ingreso: +" + ingreso + " €");
                            System.out.println("Ingreso realizado correctamente.");
                        } else {
                            System.out.println("Error: La cantidad debe ser mayor que 0.");
                        }
                    } else {
                        System.out.println("Error: Formato de cantidad no válido.");
                        sc.next();
                    }
                    break;

                case 2:
                    System.out.print("Cantidad a retirar: ");
                    if (sc.hasNextDouble()) {
                        double retirada = sc.nextDouble();
                        if (!validarCantidad(retirada)) {
                            System.out.println("Error: La cantidad debe ser mayor que 0.");
                        } else if (retirada > saldo) {
                            System.out.println("Error: Saldo insuficiente.");
                        } else {
                            saldo = realizarRetirada(saldo, retirada);
                            totalOperaciones = guardarOperacion(historial, totalOperaciones, "Retirada: -" + retirada + " €");
                            System.out.println("Retirada realizada correctamente.");
                        }
                    } else {
                        System.out.println("Error: Formato de cantidad no válido.");
                        sc.next();
                    }
                    break;

                case 3:
                    consultarSaldo(saldo);
                    break;

                case 4:
                    mostrarHistorial(historial, totalOperaciones);
                    break;

                case 5:
                    salir = true;
                    System.out.println("Saliendo del simulador...");
                    break;

                default:
                    System.out.println("Opción no válida. Elige entre 1 y 5.");
            }
            System.out.println(); // Salto de línea estético

        } while (!salir);

        sc.close();
    }

    // Método sin retorno para mostrar el menú
    public static void mostrarMenu() {
        System.out.println("=== SIMULADOR DE CUENTA BANCARIA ===");
        System.out.println("1. Realizar ingreso");
        System.out.println("2. Realizar retirada");
        System.out.println("3. Consultar saldo");
        System.out.println("4. Ver últimas " + MAX_OPERACIONES + " operaciones");
        System.out.println("5. Salir");
    }

    // Método con parámetro y retorno booleano para validar importes
    public static boolean validarCantidad(double cantidad) {
        return cantidad > 0;
    }

    // Método con parámetros y retorno para sumar al saldo
    public static double realizarIngreso(double saldoActual, double cantidad) {
        return saldoActual + cantidad;
    }

    // Método con parámetros y retorno para restar al saldo
    public static double realizarRetirada(double saldoActual, double cantidad) {
        return saldoActual - cantidad;
    }

    // Método para consultar el saldo actual
    public static void consultarSaldo(double saldoActual) {
        System.out.printf("Tu saldo actual es: %.2f €%n", saldoActual);
    }

    // Método para guardar las últimas operaciones en el array (desplaza si está lleno)
    public static int guardarOperacion(String[] historial, int total, String detalle) {
        if (total < MAX_OPERACIONES) {
            historial[total] = detalle;
            total++;
        } else {
            // Si ya hay 5 operaciones, desplazamos hacia la izquierda para borrar la más antigua
            for (int i = 0; i < MAX_OPERACIONES - 1; i++) {
                historial[i] = historial[i + 1];
            }
            historial[MAX_OPERACIONES - 1] = detalle;
        }
        return total;
    }

    // Método con bucle for para recorrer y mostrar el array de operaciones
    public static void mostrarHistorial(String[] historial, int total) {
        System.out.println("--- ÚLTIMAS OPERACIONES ---");
        if (total == 0) {
            System.out.println("Aún no se han realizado operaciones.");
        } else {
            for (int i = 0; i < total; i++) {
                System.out.println((i + 1) + ". " + historial[i]);
            }
        }
    }
}