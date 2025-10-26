# P6 - Depura y corrige los errores

*~ Álvaro Pérez*

----

## Código Original:
```java
package tema2_debug;

import java.util.Scanner;

/**
 * Programa con errores para practicar la depuración.
 * El programa pide una temperatura y muestra si hace frío, calor o temperatura templada.
 * Después, repite mientras el usuario quiera continuar.
 */
public class Temperaturas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        mostrarMensajeBienvenida()

        boolean continuar = true;

        while (false) {
            double temperatura = pedirTemperatura(sc)
            mostrarResultado(temperatura)

            System.out.print("¿Desea introducir otra temperatura? (s/n): ");
            String respuesta = sc.next();

            if (respuesta == "n" || respuesta == "N")
                continuar = false;
        }

        sc.close()
        System.out.println("Programa finalizado.")*/
    }

    public static void mostrarMensajeBienvenida() {
        System.out.println("Bienvenido al analizador de temperaturas.")
        System.out.println("Este programa indica si hace frío, calor o está templado.")
    }

    public static double pedirTemperatura(Scanner sc) {
        double t;
        do {
            System.out.print("Introduce la temperatura en grados: ");
            t = sc.nextDouble();
            if (t < -10 && t > 50) {
                System.out.println("Temperatura fuera del rango permitido (-10 a 50).")
            }
        } while (t < -10 && t > 50);
        return t;
    }

    public static void mostrarResultado(double temperatura) {
        if (temperatura < 15)
            System.out.println("Hace frío.")
        else if (temperatura >= 15 && temperatura < 30)
            System.out.println("Temperatura templada.")
        else if (temperatura >= 30)
            System.out.println("¡Hace mucho calor!")
        else
            System.out.println("Valor no reconocido.")
    }
}
```

----

## Código Corregido:

```java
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
```
----

## 🪲 ERROR DE EJECUCIÓN DETECTADO Y DEPURACIÓN

Error detectado:
Durante la depuración, al ejecutar el bucle `while (false)`, el programa **no pedía ninguna temperatura**, simplemente finalizaba directamente.

**Qué mostraba la vista de Variables / Debug:**

- El programa entraba al `main`.

- `continuar` estaba inicializado como `true`, **pero el bucle nunca se ejecutaba** porque la condición era `false`.

**Solución:**
Cambiar `while (false)` por `while (continuar)` para que el ciclo funcione correctamente.
Esto permitió al programa pedir temperaturas repetidamente hasta que el usuario introduce “n”.

---

## 🧠 REFLEXIÓN FINAL

**¿Piensas que la documentación de un programa es necesaria?**

Sí, **la documentación es totalmente necesaria ✅**
Permite que otros programadores (o el propio autor en el futuro) entiendan rápidamente qué hace el código, cómo funciona cada parte y por qué se tomaron ciertas decisiones.

Además, ayuda a **evitar errores**, **facilita el mantenimiento** y **mejora la colaboración en equipo**, especialmente en proyectos grandes o educativos.
