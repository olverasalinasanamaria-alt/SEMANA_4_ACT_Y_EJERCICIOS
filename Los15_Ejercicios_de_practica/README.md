# Documentación del Programa: 15 Ejercicios de Práctica en Java

## Introducción

En este proyecto desarrollé un programa completo en Java que integra **15 ejercicios prácticos** dentro de una sola aplicación. Cada ejercicio fue diseñado para reforzar distintos conceptos fundamentales de la programación, desde operaciones básicas hasta el uso de programación orientada a objetos.

El programa está organizado mediante un **menú principal**, lo que permite al usuario seleccionar fácilmente qué ejercicio desea ejecutar. Esto facilita la navegación, mejora la experiencia de uso y permite probar múltiples ejercicios sin reiniciar el programa.

Además, el proyecto incluye validaciones y manejo de errores, lo que hace que el programa sea más estable y cercano a un sistema real.

---

## Objetivo General del Programa

El objetivo principal de este programa es aplicar de forma práctica los conocimientos adquiridos en clase, mediante la implementación de ejercicios que integran distintos temas de Java.

En específico, este proyecto me permitió:

- Aplicar estructuras de control como `if`, `else`, `switch`, `for`, `while` y `do-while`.
- Reforzar el manejo de arreglos unidimensionales y matrices bidimensionales.
- Implementar clases, atributos, constructores y métodos.
- Utilizar programación orientada a objetos para modelar problemas reales.
- Validar entradas del usuario y manejar errores con `try-catch`.
- Simular sistemas reales como bibliotecas, inventarios, sistemas de login y calculadoras.
- Centralizar múltiples prácticas en un solo programa organizado.

---

## Descripción General del Funcionamiento

Al ejecutar el programa, se muestra un **menú principal** con las 15 opciones disponibles. Cada opción corresponde a un ejercicio diferente.

El flujo general del sistema es el siguiente:

1. El usuario visualiza el menú principal.
2. Selecciona el número del ejercicio que desea ejecutar.
3. El programa llama al método correspondiente.
4. El ejercicio se ejecuta y solicita los datos necesarios.
5. Al finalizar, el sistema regresa automáticamente al menú principal.
6. El usuario puede continuar probando otros ejercicios o salir del programa.

Este diseño permite que el programa sea modular, fácil de entender y sencillo de mantener.

---

## Desarrollo: Funcionalidades por Ejercicio

### Ejercicio 1: Suma simple

Este ejercicio permite al usuario ingresar dos números enteros y muestra la suma de ambos.

Además:

- Se valida que los datos ingresados sean numéricos.
- Se utiliza `try-catch` para evitar errores de ejecución.
- Se muestra el resultado de forma clara en pantalla.

Este ejercicio sirve como introducción a las operaciones aritméticas básicas y al manejo de errores.

---

### Ejercicio 2: Clasificación de edad

En este ejercicio, el usuario ingresa su nombre y su edad.

El programa:

- Evalúa la edad usando estructuras condicionales.
- Clasifica a la persona en diferentes categorías (niño, adolescente, adulto, adulto mayor).
- Muestra un mensaje personalizado según el rango de edad.

Este ejercicio refuerza el uso de condiciones múltiples con `if-else if`.

---

### Ejercicio 3: Tabla de multiplicar

Este ejercicio solicita un número al usuario y muestra su tabla de multiplicar del 1 al 10.

Características:

- Uso de un ciclo `for`.
- Generación automática de resultados.
- Presentación ordenada de la tabla.

Sirve para practicar estructuras repetitivas y control de iteraciones.

---

### Ejercicio 4: Arreglo de calificaciones

En este ejercicio se capturan varias calificaciones dentro de un arreglo.

El programa:

- Calcula el promedio general.
- Cuenta cuántas calificaciones están aprobadas y cuántas reprobadas.
- Muestra estadísticas simples al usuario.

Este ejercicio permite practicar el manejo de arreglos y operaciones acumulativas.

---

### Ejercicio 5: Contador de vocales y consonantes

Este ejercicio analiza una palabra ingresada por el usuario.

El sistema:

- Recorre cada carácter de la palabra.
- Identifica si es vocal o consonante.
- Lleva contadores independientes para cada tipo.

Esto refuerza el manejo de cadenas, caracteres y condiciones.

---

### Ejercicio 6: Verificar si un arreglo está ordenado

Este ejercicio permite capturar varios números y verificar si están ordenados de forma ascendente.

El programa:

- Compara cada elemento con el siguiente.
- Determina si el arreglo cumple el orden.
- Muestra un mensaje con el resultado.

Sirve para practicar comparaciones entre elementos de un arreglo.

---

### Ejercicio 7: Rectángulo (área y perímetro)

Este ejercicio utiliza programación orientada a objetos mediante la clase `Rectangulo`.

El sistema:

- Captura el ancho y el alto.
- Crea un objeto `Rectangulo`.
- Calcula el área y el perímetro usando métodos.
- Muestra los resultados al usuario.

Este ejercicio refuerza el uso de clases, constructores y métodos.

---

### Ejercicio 8: Buscar número en arreglo

En este ejercicio se implementa una búsqueda secuencial.

El programa:

- Captura un arreglo de números.
- Solicita un número a buscar.
- Recorre el arreglo elemento por elemento.
- Indica si el número fue encontrado y en qué índice.

Esto permite practicar algoritmos básicos de búsqueda.

---

### Ejercicio 9: Sistema de biblioteca

Este ejercicio simula el funcionamiento básico de una biblioteca.

El sistema permite:

- Ver la información del libro.
- Prestar ejemplares.
- Devolver ejemplares.
- Controlar cuántos libros están disponibles y prestados.

Este ejercicio refuerza la lógica de negocio y el control de estados usando clases.

---

### Ejercicio 10: Calculadora

Este ejercicio implementa una calculadora con un submenú.

El sistema:

- Permite sumar, restar, multiplicar y dividir.
- Solicita dos números por operación.
- Valida la división entre cero.
- Repite el menú hasta que el usuario decide salir.

Esto refuerza el uso de menús y estructuras repetitivas.

---

### Ejercicio 11: Productos y precio final

Este ejercicio maneja un arreglo de objetos `Producto`.

El programa:

- Captura nombre, costo e impuesto.
- Solicita un porcentaje de utilidad general.
- Calcula el precio final de cada producto.
- Muestra toda la información al usuario.

Este ejercicio refuerza el manejo de arreglos de objetos y cálculos financieros.

---

### Ejercicio 12: Palíndromo

Este ejercicio verifica si una frase es un palíndromo.

El sistema:

- Elimina espacios.
- Convierte la frase a minúsculas.
- Compara caracteres desde los extremos hacia el centro.
- Determina si la frase se lee igual al derecho y al revés.

Refuerza el manejo de strings y lógica de comparación.

---

### Ejercicio 13: Matriz de notas

Este ejercicio trabaja con una matriz bidimensional.

El programa:

- Captura notas por estudiante y por materia.
- Calcula promedios por estudiante.
- Calcula promedios por materia.
- Muestra resultados organizados.

Esto refuerza el uso de arreglos bidimensionales.

---

### Ejercicio 14: Login con intentos

Este ejercicio simula un sistema de autenticación.

El sistema:

- Solicita usuario y contraseña.
- Permite un máximo de 3 intentos.
- Bloquea el acceso si se exceden los intentos.
- Concede acceso si los datos son correctos.

Refuerza el control de intentos y validaciones.

---

### Ejercicio 15: Sistema de inventario

Este ejercicio simula un sistema básico de inventario.

El programa permite:

- Agregar artículos al inventario.
- Mostrar todos los artículos.
- Vender artículos (disminuir existencia).
- Reabastecer artículos (aumentar existencia).
- Validar que no existan cantidades negativas.

Este ejercicio integra múltiples conceptos en un sistema completo.

---

## Manejo de Errores

En todo el programa se utilizan bloques `try-catch` para:

- Prevenir que el programa termine por errores.
- Validar datos incorrectos ingresados por el usuario.
- Mantener la estabilidad del sistema.
- Limpiar el buffer del `Scanner` para evitar errores posteriores.

Esto hace que el programa sea más robusto y profesional.

---

## Código fuente del programa

```java
package Los15_Ejercicios_de_practica;

// Importo la clase Scanner para poder leer datos desde el teclado
import java.util.Scanner;

/*
 * En este comentario explico que esta clase principal junta los 15 ejercicios
 * También digo que uso un menú para que el usuario elija qué ejercicio ejecutar
 * Explico que después de cada ejercicio regreso al menú principal
 */
public class Main {

    // Creo un Scanner global para poder usarlo en todos los métodos sin repetirlo
    static Scanner sc = new Scanner(System.in);

    // Método principal donde empieza el programa
    public static void main(String[] args) {

        // Creo una variable para guardar la opción del menú
        int opcion = 0;

        // Uso un do-while para que el menú se repita hasta que el usuario elija salir
        do {

            // Muestro el título del menú en pantalla
           
            System.out.println("~ MENU DE 15 EJERCICIOS DE PRACTICA ~");
            

            // Muestro todas las opciones disponibles del menú
            System.out.println("1. Suma simple con validación :)");
            System.out.println("2. Clasificación de edad :D");
            System.out.println("3. Tabla de multiplicar :o");
            System.out.println("4. Arreglo de calificaciones :b");
            System.out.println("5. Contador de vocales :ooo");
            System.out.println("6. Verificar arreglo ordenado :)");
            System.out.println("7. Rectangulo (área y perímetro) :D");
            System.out.println("8. Buscar número en arreglo :o");
            System.out.println("9. Sistema de biblioteca :P");
            System.out.println("10. Calculadora :>");
            System.out.println("11. Productos con precio final <;");
            System.out.println("12. Palíndromo ;)");
            System.out.println("13. Matriz de notas ;D");
            System.out.println("14. Login con intentos :')");
            System.out.println("15. Inventario ;O");
            System.out.println("0. Salir :(");

            // Le pido al usuario que elija una opción
            System.out.print("Elige una opción: ");

            try {
                // Leo la opción que escribió el usuario
                opcion = sc.nextInt();
            } catch (Exception e) {
                // Si el usuario no escribe un número, muestro error
                System.out.println("Error: Debe ingresar un número.");

                // Limpio el buffer del Scanner
                sc.nextLine();

                // Asigno -1 para que no coincida con ninguna opción válida
                opcion = -1;
            }

            // Uso switch para ejecutar el ejercicio según la opción elegida
            switch (opcion) {
                case 1: ejercicio1(); break;
                case 2: ejercicio2(); break;
                case 3: ejercicio3(); break;
                case 4: ejercicio4(); break;
                case 5: ejercicio5(); break;
                case 6: ejercicio6(); break;
                case 7: ejercicio7(); break;
                case 8: ejercicio8(); break;
                case 9: ejercicio9(); break;
                case 10: ejercicio10(); break;
                case 11: ejercicio11(); break;
                case 12: ejercicio12(); break;
                case 13: ejercicio13(); break;
                case 14: ejercicio14(); break;
                case 15: ejercicio15(); break;

                // Si elige 0, muestro mensaje de salida
                case 0: System.out.println("Saliendo del programa... byeee!!! :D"); break;

                // Si no es ninguna opción válida
                default: System.out.println("Opción inválida :( por favor intenta de nuevo.");
            }

        // El ciclo se repite mientras la opción NO sea 0
        } while (opcion != 0);

        // Cierro el Scanner cuando termina el programa
        sc.close();
    }

    // ================= EJERCICIO 1 =================
    static void ejercicio1() {

        // Muestro el título del ejercicio 1
        System.out.println("\nEJERCICIO 1: SUMA SIMPLE");

        // Declaro dos variables para guardar los números
        int a = 0, b = 0;

        try {
            // Pido el primer número
            System.out.print("Primer número: ");
            a = sc.nextInt();

            // Pido el segundo número
            System.out.print("Segundo número: ");
            b = sc.nextInt();

            // Calculo la suma de los dos números
            int suma = a + b;

            // Muestro el resultado de la suma
            System.out.println("La suma de " + a + " y " + b + " es: " + suma);

        } catch (Exception e) {
            // Si hay error al capturar números, muestro mensaje
            System.out.println("Error: Debe ingresar números enteros.");

            // Limpio el buffer
            sc.nextLine();
        }
    }

    // ================= EJERCICIO 2 =================
    static void ejercicio2() {

        // Muestro el título del ejercicio 2
        System.out.println("\nEJERCICIO 2: CLASIFICACIÓN DE EDAD");

        // Limpio el buffer antes de leer texto
        sc.nextLine();

        // Pido el nombre
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        try {
            // Pido la edad
            System.out.print("Edad: ");
            int edad = sc.nextInt();

            // Evalúo la edad usando if y else if
            if (edad < 13) {
                System.out.println("Hola " + nombre + ", eres un niño.");
            } else if (edad <= 17) {
                System.out.println("Hola " + nombre + ", eres un adolescente.");
            } else if (edad <= 64) {
                System.out.println("Hola " + nombre + ", eres un adulto.");
            } else {
                System.out.println("Hola " + nombre + ", eres un adulto mayor.");
            }

        } catch (Exception e) {
            // Muestro error si la edad no es válida
            System.out.println("Error: Edad inválida.");

            // Limpio el buffer
            sc.nextLine();
        }
    }

    // ================= EJERCICIO 3 =================
    static void ejercicio3() {

        // Muestro el título del ejercicio 3
        System.out.println("\nEJERCICIO 3: TABLA DE MULTIPLICAR");

        try {
            // Pido un número al usuario
            System.out.print("Ingresa un número del 1 al 10: ");
            int num = sc.nextInt();

            // Uso un for para mostrar la tabla del 1 al 10
            for (int i = 1; i <= 10; i++) {

                // Muestro cada multiplicación
                System.out.println(num + " x " + i + " = " + (num * i));
            }

        } catch (Exception e) {
            // Muestro error si no se ingresa un entero
            System.out.println("Error: Debe ingresar un número entero.");

            // Limpio el buffer
            sc.nextLine();
        }
    }

    // ================= EJERCICIO 4 =================
    static void ejercicio4() {

        // Muestro el título del ejercicio 4
        System.out.println("\nEJERCICIO 4: CALIFICACIONES");

        try {
            // Pido cuántas calificaciones va a ingresar
            System.out.print("¿Cuántas calificaciones (máx 10)?: ");
            int n = sc.nextInt();

            // Creo un arreglo para guardar las calificaciones
            double[] cal = new double[n];

            // Variables para contar aprobadas y reprobadas
            int aprobadas = 0;
            int reprobadas = 0;

            // Variable para sumar todas las calificaciones
            double suma = 0;

            // Ciclo para capturar cada calificación
            for (int i = 0; i < n; i++) {
                System.out.print("Calificación " + (i + 1) + ": ");
                cal[i] = sc.nextDouble();

                // Sumo la calificación al total
                suma += cal[i];

                // Verifico si está aprobada o reprobada
                if (cal[i] >= 70) {
                    aprobadas++;
                } else {
                    reprobadas++;
                }
            }

            // Calculo el promedio
            double promedio = suma / n;

            // Muestro resultados
            System.out.println("Promedio: " + promedio);
            System.out.println("Aprobadas: " + aprobadas);
            System.out.println("Reprobadas: " + reprobadas);

        } catch (Exception e) {
            // Muestro error si hay problema al capturar datos
            System.out.println("Error en captura.");

            // Limpio el buffer
            sc.nextLine();
        }
    }

    // ================= EJERCICIO 5 =================
    static void ejercicio5() {

        // Muestro el título del ejercicio 5
        System.out.println("\nEJERCICIO 5: VOCALES Y CONSONANTES");

        // Limpio el buffer
        sc.nextLine();

        // Pido una palabra al usuario
        System.out.print("Palabra: ");
        String palabra = sc.nextLine().toLowerCase();

        // Contadores de vocales y consonantes
        int vocales = 0;
        int consonantes = 0;

        // Recorro cada carácter de la palabra
        for (int i = 0; i < palabra.length(); i++) {

            // Obtengo el carácter actual
            char c = palabra.charAt(i);

            // Verifico si es una letra
            if (Character.isLetter(c)) {

                // Verifico si es vocal
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vocales++;
                } else {
                    consonantes++;
                }
            }
        }

        // Muestro los resultados
        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);
    }

    // ================= EJERCICIO 6 =================
    static void ejercicio6() {

        // Muestro el título del ejercicio 6
        System.out.println("\nEJERCICIO 6: ARREGLO ORDENADO");

        try {
            // Pido cuántos números va a ingresar
            System.out.print("Cantidad de números: ");
            int n = sc.nextInt();

            // Creo el arreglo
            int[] arr = new int[n];

            // Capturo cada número
            for (int i = 0; i < n; i++) {
                System.out.print("Número " + (i + 1) + ": ");
                arr[i] = sc.nextInt();
            }

            // Supongo que está ordenado
            boolean ordenado = true;

            // Comparo cada elemento con el anterior
            for (int i = 1; i < n; i++) {
                if (arr[i] < arr[i - 1]) {
                    ordenado = false;
                    break;
                }
            }

            // Muestro si está ordenado o no
            if (ordenado) {
                System.out.println("El arreglo está ordenado.");
            } else {
                System.out.println("El arreglo NO está ordenado.");
            }

        } catch (Exception e) {
            // Muestro error si hay problema en datos
            System.out.println("Error en datos.");

            // Limpio buffer
            sc.nextLine();
        }
    }

    // ================= EJERCICIO 7 =================
    static void ejercicio7() {

        // Muestro el título del ejercicio 7
        System.out.println("\nEJERCICIO 7: RECTANGULO");

        try {
            // Pido el ancho del rectángulo
            System.out.print("Ancho: ");
            double ancho = sc.nextDouble();

            // Pido el alto del rectángulo
            System.out.print("Alto: ");
            double alto = sc.nextDouble();

            // Creo un objeto Rectangulo con los datos
            Rectangulo r = new Rectangulo(ancho, alto);

            // Muestro el área usando el método
            System.out.println("Área: " + r.calcularArea());

            // Muestro el perímetro usando el método
            System.out.println("Perímetro: " + r.calcularPerimetro());

        } catch (Exception e) {
            // Muestro error si hay problema con los datos
            System.out.println("Error en datos.");

            // Limpio buffer
            sc.nextLine();
        }
    }

    // Clase Rectangulo
    static class Rectangulo {

        // Atributo para guardar el ancho
        private double ancho;

        // Atributo para guardar el alto
        private double alto;

        // Constructor para inicializar ancho y alto
        public Rectangulo(double ancho, double alto) {
            this.ancho = ancho;
            this.alto = alto;
        }

        // Método para calcular el área
        public double calcularArea() {
            return ancho * alto;
        }

        // Método para calcular el perímetro
        public double calcularPerimetro() {
            return 2 * (ancho + alto);
        }
    }
    // ================= EJERCICIO 8 =================
    static void ejercicio8() {

        // Muestro el título del ejercicio 8
        System.out.println("\nEJERCICIO 8: BUSCAR NÚMERO");

        try {
            // Pido cuántos números va a ingresar el usuario
            System.out.print("Cantidad de números: ");
            int n = sc.nextInt();

            // Creo un arreglo para guardar los números
            int[] arr = new int[n];

            // Capturo cada número en el arreglo
            for (int i = 0; i < n; i++) {
                System.out.print("Número " + (i + 1) + ": ");
                arr[i] = sc.nextInt();
            }

            // Pido el número que se va a buscar
            System.out.print("Número a buscar: ");
            int x = sc.nextInt();

            // Variable para guardar el índice donde se encuentre
            int indice = -1;

            // Recorro el arreglo para buscar el número
            for (int i = 0; i < n; i++) {
                if (arr[i] == x) {
                    indice = i;
                    break;
                }
            }

            // Verifico si se encontró el número
            if (indice != -1) {
                System.out.println("Se encontró en el índice: " + indice);
            } else {
                System.out.println("No se encontró el número.");
            }

        } catch (Exception e) {
            // Muestro error si hay problema con los datos
            System.out.println("Error en datos.");

            // Limpio el buffer
            sc.nextLine();
        }
    }

    // ================= EJERCICIO 9 =================
    static void ejercicio9() {

        // Muestro el título del ejercicio 9
        System.out.println("\nEJERCICIO 9: BIBLIOTECA");

        // Creo un objeto Libro con datos iniciales
        Libro libro = new Libro("Java Básico", "Autor X", 3);

        // Variable para controlar el submenú
        int op = 0;

        // Uso un do-while para repetir el menú de biblioteca
        do {
            System.out.println("\n1. Ver info");
            System.out.println("2. Prestar");
            System.out.println("3. Devolver");
            System.out.println("4. Salir");
            System.out.print("Opción: ");

            // Leo la opción del usuario
            op = sc.nextInt();

            // Uso switch para controlar las opciones
            switch (op) {

                // Muestro la información del libro
                case 1: 
                    libro.mostrarInfo(); 
                    break;

                // Intento prestar un libro
                case 2:
                    if (libro.prestar()) 
                        System.out.println("Préstamo exitoso.");
                    else 
                        System.out.println("No hay ejemplares disponibles.");
                    break;

                // Intento devolver un libro
                case 3:
                    if (libro.devolver()) 
                        System.out.println("Devolución exitosa.");
                    else 
                        System.out.println("No hay ejemplares prestados.");
                    break;
            }

        // El ciclo se repite hasta que elija salir
        } while (op != 4);
    }

    // Clase Libro
    static class Libro {

        // Atributo para el título del libro
        private String titulo;

        // Atributo para el autor
        private String autor;

        // Atributo para el total de libros
        private int total;

        // Atributo para libros prestados
        private int prestados = 0;

        // Constructor para inicializar el libro
        public Libro(String t, String a, int total) {
            this.titulo = t;
            this.autor = a;
            this.total = total;
        }

        // Método para prestar un libro
        public boolean prestar() {

            // Verifico si hay libros disponibles
            if (total - prestados > 0) {
                prestados++;
                return true;
            }
            return false;
        }

        // Método para devolver un libro
        public boolean devolver() {

            // Verifico si hay libros prestados
            if (prestados > 0) {
                prestados--;
                return true;
            }
            return false;
        }

        // Método para mostrar la información del libro
        public void mostrarInfo() {
            System.out.println("Título: " + titulo);
            System.out.println("Autor: " + autor);
            System.out.println("Total: " + total);
            System.out.println("Prestados: " + prestados);
            System.out.println("Disponibles: " + (total - prestados));
        }
    }

    // ================= EJERCICIO 10 =================
    static void ejercicio10() {

        // Muestro el título del ejercicio 10
        System.out.println("\nEJERCICIO 10: CALCULADORA");

        // Variable para guardar la opción del submenú
        int op;

        // Ciclo para repetir la calculadora
        do {
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            // Leo la opción elegida
            op = sc.nextInt();

            // Verifico si es una operación válida
            if (op >= 1 && op <= 4) {

                // Pido el primer número
                System.out.print("Número 1: ");
                double a = sc.nextDouble();

                // Pido el segundo número
                System.out.print("Número 2: ");
                double b = sc.nextDouble();

                // Uso switch para realizar la operación
                switch (op) {
                    case 1: 
                        System.out.println("Resultado: " + (a + b)); 
                        break;

                    case 2: 
                        System.out.println("Resultado: " + (a - b)); 
                        break;

                    case 3: 
                        System.out.println("Resultado: " + (a * b)); 
                        break;

                    case 4:
                        // Verifico que no se divida entre cero
                        if (b == 0) {
                            System.out.println("Error: no se puede dividir entre cero.");
                        } else {
                            System.out.println("Resultado: " + (a / b));
                        }
                        break;
                }
            }

        // Se repite hasta que el usuario elija salir
        } while (op != 5);
    }

    // ================= EJERCICIO 11 =================
    static void ejercicio11() {

        // Muestro el título del ejercicio 11
        System.out.println("\nEJERCICIO 11: PRODUCTOS Y PRECIO FINAL");

        try {
            // Pido cuántos productos va a capturar
            System.out.print("¿Cuántos productos (máx 5)?: ");
            int n = sc.nextInt();

            // Limito el máximo a 5 productos
            if (n > 5) n = 5;

            // Creo el arreglo de productos
            Producto[] productos = new Producto[n];

            // Ciclo para capturar cada producto
            for (int i = 0; i < n; i++) {

                // Limpio el buffer
                sc.nextLine();

                System.out.println("\nProducto " + (i + 1));

                // Pido el nombre del producto
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                // Pido el costo
                System.out.print("Costo: ");
                double costo = sc.nextDouble();

                // Pido el impuesto
                System.out.print("Impuesto (%): ");
                double impuesto = sc.nextDouble();

                // Creo el objeto Producto con los datos
                productos[i] = new Producto(nombre, costo, impuesto);
            }

            // Pido el porcentaje de utilidad general
            System.out.print("\nPorcentaje de utilidad general: ");
            double utilidad = sc.nextDouble();

            // Muestro los resultados finales
            for (int i = 0; i < n; i++) {

                // Calculo el precio final del producto
                double precioFinal = productos[i].calcularPrecio(utilidad);

                // Muestro toda la información del producto
                System.out.println("Producto: " + productos[i].getNombre()
                        + " | Costo: " + productos[i].getCosto()
                        + " | Impuesto: " + productos[i].getImpuesto()
                        + " | Precio final: " + precioFinal);
            }

        } catch (Exception e) {
            // Muestro error si hay problema en captura
            System.out.println("Error en captura de datos.");

            // Limpio el buffer
            sc.nextLine();
        }
    }

    // Clase Producto
    static class Producto {

        // Atributo para el nombre
        private String nombre;

        // Atributo para el costo
        private double costo;

        // Atributo para el impuesto
        private double impuesto;

        // Constructor para inicializar los datos del producto
        public Producto(String nombre, double costo, double impuesto) {
            this.nombre = nombre;
            this.costo = costo;
            this.impuesto = impuesto;
        }

        // Método para obtener el nombre
        public String getNombre() {
            return nombre;
        }

        // Método para obtener el costo
        public double getCosto() {
            return costo;
        }

        // Método para obtener el impuesto
        public double getImpuesto() {
            return impuesto;
        }

        // Método para calcular el precio final
        public double calcularPrecio(double utilidad) {

            // Calculo la utilidad en dinero
            double util = costo * (utilidad / 100);

            // Calculo el impuesto en dinero
            double imp = costo * (impuesto / 100);

            // Regreso la suma de costo + utilidad + impuesto
            return costo + util + imp;
        }
    }

    // ================= EJERCICIO 12 =================
    static void ejercicio12() {

        // Muestro el título del ejercicio 12
        System.out.println("\nEJERCICIO 12: PALÍNDROMO");

        // Limpio el buffer
        sc.nextLine();

        // Pido una frase al usuario
        System.out.print("Ingresa una frase: ");
        String frase = sc.nextLine();

        // Quito espacios y convierto todo a minúsculas
        String limpia = frase.replace(" ", "").toLowerCase();

        // Variable para asumir que sí es palíndromo
        boolean esPalindromo = true;

        // Índice inicial
        int i = 0;

        // Índice final
        int j = limpia.length() - 1;

        // Comparo letras desde los extremos hacia el centro
        while (i < j) {
            if (limpia.charAt(i) != limpia.charAt(j)) {
                esPalindromo = false;
                break;
            }
            i++;
            j--;
        }

        // Muestro el resultado
        if (esPalindromo) {
            System.out.println("La frase es un palíndromo.");
        } else {
            System.out.println("La frase NO es un palíndromo.");
        }
    }

    // ================= EJERCICIO 13 =================
    static void ejercicio13() {

        // Muestro el título del ejercicio 13
        System.out.println("\nEJERCICIO 13: MATRIZ DE NOTAS");

        try {
            // Pido número de estudiantes
            System.out.print("Número de estudiantes (máx 5): ");
            int f = sc.nextInt();

            // Pido número de materias
            System.out.print("Número de materias (máx 5): ");
            int c = sc.nextInt();

            // Limito máximos
            if (f > 5) f = 5;
            if (c > 5) c = 5;

            // Creo la matriz de notas
            double[][] notas = new double[f][c];

            // Capturo todas las notas
            for (int i = 0; i < f; i++) {
                for (int j = 0; j < c; j++) {
                    System.out.print("Nota estudiante " + i + ", materia " + j + ": ");
                    notas[i][j] = sc.nextDouble();
                }
            }

            // Calculo promedio por estudiante
            for (int i = 0; i < f; i++) {
                double suma = 0;
                for (int j = 0; j < c; j++) {
                    suma += notas[i][j];
                }
                System.out.println("Promedio estudiante " + i + ": " + (suma / c));
            }

            // Calculo promedio por materia
            for (int j = 0; j < c; j++) {
                double suma = 0;
                for (int i = 0; i < f; i++) {
                    suma += notas[i][j];
                }
                System.out.println("Promedio materia " + j + ": " + (suma / f));
            }

        } catch (Exception e) {
            // Muestro error si hay problema
            System.out.println("Error en captura.");

            // Limpio buffer
            sc.nextLine();
        }
    }

    // ================= EJERCICIO 14 =================
    static void ejercicio14() {

        // Muestro el título del ejercicio 14
        System.out.println("\nEJERCICIO 14: LOGIN");

        // Defino el usuario correcto
        String usuarioCorrecto = "admin";

        // Defino la contraseña correcta
        String passCorrecta = "1234";

        // Contador de intentos
        int intentos = 0;

        // Variable para saber si ya tuvo acceso
        boolean acceso = false;

        // Limpio el buffer
        sc.nextLine();

        // Ciclo para máximo 3 intentos
        while (intentos < 3 && !acceso) {

            // Pido el usuario
            System.out.print("Usuario: ");
            String user = sc.nextLine();

            // Pido la contraseña
            System.out.print("Contraseña: ");
            String pass = sc.nextLine();

            // Verifico si coinciden
            if (user.equals(usuarioCorrecto) && pass.equals(passCorrecta)) {
                System.out.println("Acceso concedido.");
                acceso = true;
            } else {
                intentos++;
                if (intentos < 3) {
                    System.out.println("Datos incorrectos. Te quedan " + (3 - intentos) + " intentos.");
                }
            }
        }

        // Si no logró acceso después de 3 intentos
        if (!acceso) {
            System.out.println("Cuenta bloqueada.");
        }
    }

    // ================= EJERCICIO 15 =================
    static void ejercicio15() {

        // Muestro el título del ejercicio 15
        System.out.println("\nEJERCICIO 15: INVENTARIO");

        // Creo un arreglo para el inventario con máximo 5 artículos
        Articulo[] inventario = new Articulo[5];

        // Variable para controlar el menú
        int op;

        // Menú principal del inventario
        do {
            System.out.println("\n1. Agregar artículo");
            System.out.println("2. Mostrar artículos");
            System.out.println("3. Vender artículo");
            System.out.println("4. Reabastecer artículo");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            // Leo la opción
            op = sc.nextInt();

            switch (op) {

                case 1:
                    // Busco una posición libre en el inventario
                    int pos = -1;
                    for (int i = 0; i < inventario.length; i++) {
                        if (inventario[i] == null) {
                            pos = i;
                            break;
                        }
                    }

                    // Si no hay espacio
                    if (pos == -1) {
                        System.out.println("Inventario lleno.");
                        break;
                    }

                    // Capturo datos del artículo
                    sc.nextLine();
                    System.out.print("Código: ");
                    String cod = sc.nextLine();

                    System.out.print("Descripción: ");
                    String desc = sc.nextLine();

                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();

                    System.out.print("Existencia inicial: ");
                    int ex = sc.nextInt();

                    // Creo el artículo y lo guardo en el inventario
                    inventario[pos] = new Articulo(cod, desc, precio, ex);
                    System.out.println("Artículo agregado correctamente.");
                    break;

                case 2:
                    // Muestro todos los artículos
                    for (int i = 0; i < inventario.length; i++) {
                        if (inventario[i] != null) {
                            inventario[i].mostrar();
                        }
                    }
                    break;

                case 3:
                    // Vender artículo
                    sc.nextLine();
                    System.out.print("Código del artículo: ");
                    String codV = sc.nextLine();

                    System.out.print("Cantidad a vender: ");
                    int cantV = sc.nextInt();

                    boolean encontradoV = false;

                    // Busco el artículo por código
                    for (int i = 0; i < inventario.length; i++) {
                        if (inventario[i] != null && inventario[i].getCodigo().equals(codV)) {
                            encontradoV = true;
                            inventario[i].actualizarExistencia(-cantV);
                        }
                    }

                    if (!encontradoV) {
                        System.out.println("Artículo no encontrado.");
                    }
                    break;

                case 4:
                    // Reabastecer artículo
                    sc.nextLine();
                    System.out.print("Código del artículo: ");
                    String codR = sc.nextLine();

                    System.out.print("Cantidad a agregar: ");
                    int cantR = sc.nextInt();

                    boolean encontradoR = false;

                    // Busco el artículo por código
                    for (int i = 0; i < inventario.length; i++) {
                        if (inventario[i] != null && inventario[i].getCodigo().equals(codR)) {
                            encontradoR = true;
                            inventario[i].actualizarExistencia(cantR);
                        }
                    }

                    if (!encontradoR) {
                        System.out.println("Artículo no encontrado.");
                    }
                    break;
            }

        } while (op != 5);
    }

    // Clase Articulo
    static class Articulo {

        // Atributo para el código
        private String codigo;

        // Atributo para la descripción
        private String descripcion;

        // Atributo para el precio
        private double precio;

        // Atributo para la existencia
        private int existencia;

        // Constructor para inicializar el artículo
        public Articulo(String codigo, String descripcion, double precio, int existencia) {
            this.codigo = codigo;
            this.descripcion = descripcion;
            this.precio = precio;
            this.existencia = existencia;
        }

        // Método para obtener el código
        public String getCodigo() {
            return codigo;
        }

        // Método para mostrar los datos del artículo
        public void mostrar() {
            System.out.println("Código: " + codigo
                    + ", Descripción: " + descripcion
                    + ", Precio: " + precio
                    + ", Existencia: " + existencia);
        }

        // Método para actualizar la existencia
        public void actualizarExistencia(int cantidad) {

            // Verifico que no quede negativa la existencia
            if (existencia + cantidad < 0) {
                System.out.println("No hay suficiente existencia para realizar la operación.");
            } else {
                existencia += cantidad;
                System.out.println("Operación realizada. Nueva existencia: " + existencia);
            }
        }
    }
}
```
## Conclusión

Con este proyecto logré integrar de forma práctica muchos conceptos importantes de Java. Pude aplicar:

- Lógica de programación.
- Programación orientada a objetos.
- Menús interactivos.
- Manejo de errores.
- Simulación de sistemas reales.

Este programa me permitió fortalecer mi razonamiento lógico y entender cómo estructurar aplicaciones más grandes de forma ordenada. Considero que este proyecto representa un avance importante en mi aprendizaje y me prepara para desarrollar programas más complejos en el futuro.
