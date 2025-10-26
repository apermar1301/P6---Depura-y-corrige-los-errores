package tema2_debug;

import java.util.Scanner;

/**
 * Programa con errores para practicar la depuración. El programa pide una
 * temperatura y muestra si hace frío, calor o temperatura templada. Después,
 * repite mientras el usuario quiera continuar.
 */
public class temperaturas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		mostrarMensajeBienvenida(); // AP20251014: faltaba el punto y coma

		boolean continuar = true;

		while (continuar) { // AP20251014: estaba puesto "false", nunca se ejecutaba el bucle
			double temperatura = pedirTemperatura(sc); // AP20251014: faltaba el punto y coma
			mostrarResultado(temperatura); // AP20251014: faltaba el punto y coma

			System.out.print("¿Desea introducir otra temperatura? (s/n): ");
			String respuesta = sc.next();

			// AP20251014: comparación incorrecta de cadenas, se debe usar equalsIgnoreCase
			if (respuesta.equalsIgnoreCase("n")) {
				continuar = false;
			}
		}

		sc.close(); // AP20251014: faltaba el punto y coma
		System.out.println("Programa finalizado."); // AP20251014: había un comentario sin cerrar
	}

	public static void mostrarMensajeBienvenida() {
		System.out.println("Bienvenido al analizador de temperaturas."); // AP20251014: faltaba el punto y coma
		System.out.println("Este programa indica si hace frío, calor o está templado."); // AP20251014: faltaba el punto
																							// y coma
	}

	public static double pedirTemperatura(Scanner sc) {
		double t;
		do {
			System.out.print("Introduce la temperatura en grados: ");
			t = sc.nextDouble();

			// AP20251014: condición incorrecta, debía ser OR (||) en lugar de AND (&&)
			if (t < -10 || t > 50) {
				System.out.println("Temperatura fuera del rango permitido (-10 a 50)."); // AP20251014: faltaba el punto
																							// y coma
			}
		} while (t < -10 || t > 50);
		return t;
	}

	public static void mostrarResultado(double temperatura) {
		if (temperatura < 15) {
			System.out.println("Hace frío."); // AP20251014: faltaba el punto y coma
		} else if (temperatura >= 15 && temperatura < 30) {
			System.out.println("Temperatura templada."); // AP20251014: faltaba el punto y coma
		} else if (temperatura >= 30) {
			System.out.println("¡Hace mucho calor!"); // AP20251014: faltaba el punto y coma
		} else {
			System.out.println("Valor no reconocido."); // AP20251014: faltaba el punto y coma
		}
	}
}
