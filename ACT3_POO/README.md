# Actividad 3 – Programación Orientada a Objetos (POO)

## Alumna  
Ana María Olvera Salinas

## Materia  
Programación Orientada a Objetos

## Actividad  
Actividad 3 – Desarrollo completo de un programa orientado a objetos en Java

---

## Introducción detallada

En esta Actividad 3 desarrollé un programa en Java aplicando de forma práctica y consciente los principios de la Programación Orientada a Objetos (POO). El objetivo no fue únicamente que el programa funcionara, sino demostrar que comprendo qué hace cada parte del código, por qué es necesaria, para qué se utiliza y cómo se relaciona con los conceptos teóricos vistos en las clase.

A lo largo del desarrollo trabajé con clases, objetos, encapsulamiento, métodos, manejo de excepciones, entrada de datos por teclado y comparación de información entre objetos. Todo el programa fue pensado para que sea claro, ordenado, entendible y bien estructurado, tanto para mí como para cualquier persona que lo revise.

Este README funciona como un reporte completo de la actividad, donde explico paso a paso todo lo que hice, las decisiones que tomé y lo que aprendí durante el proceso.

---

## Objetivo general de la actividad

El objetivo principal de esta actividad fue diseñar y programar un sistema sencillo que permitiera manejar información de productos, aplicando los conceptos básicos de la Programación Orientada a Objetos, asegurando así:

- Correcta separación de responsabilidades.  
- Uso adecuado de clases y objetos.  
- Protección de datos mediante encapsulamiento.  
- Uso de métodos para operar sobre los datos.  
- Interacción con el usuario.  
- Manejo de errores.  
- Comparación lógica entre objetos.

---

## Objetivos específicos

- Crear una clase Producto con atributos privados.  
- Implementar métodos de acceso (get) y modificación (set).  
- Crear métodos que muestren información y realicen cálculos.  
- Implementar una clase principal que controle el flujo del programa.  
- Utilizar Scanner para la entrada de datos.  
- Implementar un menú interactivo.  
- Manejar errores con estructuras try-catch.  
- Comparar dos productos usando un método estático.  
- Mostrar resultados claros y comprensibles.  
- Documentar todo el proceso de forma detallada.

---

## Estructura lógica del programa

El programa está dividido en dos clases principales, cada una con un propósito bien definido:

- Producto: representa el modelo del producto y contiene toda la lógica relacionada con él.  
- Main: controla la ejecución del programa y la interacción con el usuario.

Esta estructura me permitió aplicar correctamente el enfoque de la Programación Orientada a Objetos, donde cada clase tiene una responsabilidad clara y específica.

---

## Clase Producto

### Propósito de la clase

La clase Producto fue creada para modelar un producto del mundo real dentro del programa. En esta clase se concentra toda la información y los comportamientos que pertenecen exclusivamente al producto, evitando mezclar esta lógica con la clase principal.

---

### Encapsulamiento y atributos privados

Todos los atributos de la clase Producto son privados porque:

- Protegen la información del producto.  
- Evitan modificaciones directas desde otras clases.  
- Obligan a utilizar métodos para acceder a los datos.  
- Refuerzan el principio de encapsulamiento.

Los atributos representan datos esenciales y reales de un producto, lo que facilita comprender el funcionamiento del programa incluso sin ver el código.

---

### Métodos getters y setters: función y utilidad

Los métodos getters y setters permiten:

- Acceder a los datos sin romper el encapsulamiento.  
- Modificar los valores de forma segura y controlada.  
- Mantener consistencia en la información del objeto.

Gracias a estos métodos comprendí la importancia de no acceder directamente a los atributos de una clase.

---

### Método para mostrar la información del producto

Este método fue creado para centralizar la impresión de los datos del producto. Su función principal es:

- Mostrar todos los atributos de manera ordenada.  
- Evitar la duplicación de código en la clase principal.  
- Mantener la lógica del producto dentro de su propia clase.

---

### Método para el cálculo del precio de venta

El método de cálculo del precio de venta fue diseñado para cumplir exactamente con las indicaciones de la actividad. Este método:

- Recibe un porcentaje de utilidad.  
- Calcula el precio con utilidad incluida.  
- Aplica el porcentaje de impuesto correspondiente.  
- Devuelve el precio final de venta.

Este proceso me permitió reforzar el uso de métodos funcionales que devuelven valores y pueden ser reutilizados en otras partes del programa.

---

## Clase principal Main

### Función de la clase Main

La clase Main es el punto de inicio del programa. Su función principal es coordinar todo el funcionamiento de la aplicación, desde la interacción con el usuario hasta la ejecución de los métodos de otras clases.

---

### Creación y uso de objetos

Desde la clase Main se crean dos objetos de tipo Producto, ya que la actividad solicita comparar dos productos distintos. Esto me permitió:

- Trabajar con múltiples objetos de una misma clase.  
- Entender cómo cada objeto mantiene su propia información.  
- Pasar objetos como parámetros a métodos.

---

### Menú interactivo

El menú interactivo fue implementado para facilitar el uso del programa. A través de él, el usuario puede seleccionar qué acción desea realizar. El uso de un ciclo permite que el menú se repita mientras el usuario lo decida.

Gracias a este menú aprendí a manejar el control del flujo del programa y a validar acciones antes de ejecutarlas.

---

### Manejo de errores con try-catch

El uso de estructuras try-catch fue fundamental para manejar errores en la entrada de datos, especialmente al capturar valores numéricos. Esto permitió:

- Evitar que el programa se detenga inesperadamente.  
- Mostrar mensajes claros cuando ocurre un error.  
- Hacer el programa más robusto y confiable.

---

### Método estático para comparar productos

El método compararProductos es estático porque no depende de una instancia de la clase Main. Este método:

- Recibe dos objetos de tipo Producto.  
- Calcula el precio de venta de cada uno.  
- Compara los resultados obtenidos.  
- Devuelve un mensaje indicando cuál producto tiene mayor precio o si ambos son iguales.

Este apartado reforzó mi comprensión sobre el uso de métodos estáticos y el paso de objetos como parámetros.

---

## Aprendizajes obtenidos

Durante el desarrollo de esta actividad aprendí:

- A diseñar clases con responsabilidades claras.  
- A aplicar el encapsulamiento de manera correcta.  
- A trabajar con métodos que devuelven valores.  
- A manejar múltiples objetos en un programa.  
- A capturar datos del usuario de forma segura.  
- A manejar errores mediante excepciones.  
- A estructurar programas completos en Java.  
- A documentar correctamente un proyecto de programación.

---

## Reflexión personal

Esta actividad me permitió comprender que la Programación Orientada a Objetos no solo consiste en escribir código, sino en pensar cómo organizarlo, cómo proteger los datos y cómo hacer que el programa sea entendible y mantenible.

Considero que este trabajo cumple completamente con los requisitos solicitados y demuestra mi comprensión de los conceptos vistos en clase y su aplicación práctica.

---

## Código fuente del programa Main

```java
package ACT3_POO;

// Importo Scanner para poder leer datos desde la terminal
import java.util.Scanner;

// Declaro la clase principal Main
public class Main {

    // Creo el primer producto para usarlo durante todo el programa
    static Producto producto1 = new Producto();

    // Creo el segundo producto para usarlo durante todo el programa
    static Producto producto2 = new Producto();

    // Creo el Scanner para leer datos del teclado
    static Scanner sc = new Scanner(System.in);

    // Creo una variable booleana para saber si ya capturé los productos
    // Inicia en false porque al inicio no hay datos
    static boolean productosCapturados = false;

    // Método principal donde inicia el programa
    public static void main(String[] args) {

        // Variable para guardar la opción del menú
        int opcion;

        // Variable para saber si el usuario quiere volver al menú
        char volverMenu;

        // Uso un ciclo do-while para mostrar el menú solo cuando el usuario lo desee
        do {

            // Muestro el menú principal
            System.out.println("\n~ :D MENÚ DE PRODUCTOS :D ~");
            System.out.println("1. Capturar datos de los productos");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Comparar precios de venta");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");

            // Leo la opción seleccionada
            opcion = sc.nextInt();

            // Limpio el buffer
            sc.nextLine();

            // Uso switch para ejecutar la opción elegida
            switch (opcion) {

                case 1:
                    // Capturo los datos de los productos
                    capturarProductos();

                    // Marco que ya se capturaron los productos
                    productosCapturados = true;
                    break;

                case 2:
                    // Verifico si primero se capturaron los productos
                    if (!productosCapturados) {
                        System.out.println("Primero debes capturar los productos usando la opción 1 :)");
                    } else {
                        System.out.println("\nProducto 1:");
                        producto1.muestraProducto();

                        System.out.println("\nProducto 2:");
                        producto2.muestraProducto();
                    }
                    break;

                case 3:
                    // Verifico si primero se capturaron los productos
                    if (!productosCapturados) {
                        System.out.println("Primero debes capturar los productos usando la opción 1 :o");
                    } else {
                        System.out.println(compararProductos(producto1, producto2));
                    }
                    break;

                case 4:
                    // Salgo del programa
                    System.out.println("El programa ha finalizado, byeee vuelva pronto :D.");
                    return;

                default:
                    // Si el usuario escribe una opción incorrecta
                    System.out.println("Opción no válida :(");
            }

            // Pregunto si desea volver a ver el menú
            System.out.print("\n¿Deseas volver al menú? :) (s/n): ");

            // Leo la respuesta y la convierto a minúscula
            volverMenu = sc.nextLine().toLowerCase().charAt(0);

        // El menú solo se repite si el usuario escribe 's'
        } while (volverMenu == 's');
    }

    // Método para capturar los datos de los dos productos
    public static void capturarProductos() {

        try {
            System.out.println("\n~ Datos del Producto 1 ~");

            System.out.print("Código: ");
            producto1.setCodigo(sc.nextLine());

            System.out.print("Tipo: ");
            producto1.setTipo(sc.nextLine());

            System.out.print("Descripción: ");
            producto1.setDescripcion(sc.nextLine());

            System.out.print("Costo: ");
            producto1.setCosto(sc.nextDouble());

            System.out.print("Impuesto (%): ");
            producto1.setImpuesto(sc.nextDouble());

            sc.nextLine();

            System.out.println("\n~ Datos del Producto 2 ~");

            System.out.print("Código: ");
            producto2.setCodigo(sc.nextLine());

            System.out.print("Tipo: ");
            producto2.setTipo(sc.nextLine());

            System.out.print("Descripción: ");
            producto2.setDescripcion(sc.nextLine());

            System.out.print("Costo: ");
            producto2.setCosto(sc.nextDouble());

            System.out.print("Impuesto (%): ");
            producto2.setImpuesto(sc.nextDouble());

            sc.nextLine();

        } catch (Exception e) {
            System.out.println("Error al ingresar los datos :o. Asegúrate de usar números correctamente:))).");
            sc.nextLine();
        }
    }

    // Método para comparar los precios de venta de los productos
    public static String compararProductos(Producto p1, Producto p2) {

        // Defino el porcentaje de utilidad
        double utilidad = 20;

        // Calculo los precios finales
        double precio1 = p1.calcularPrecio(utilidad);
        double precio2 = p2.calcularPrecio(utilidad);

        // Comparo y regreso el resultado
        
        if (precio1 > precio2) {
           return "El producto con mayor precio de venta es: " 
           + p1.getDescripcion() + " ($" + precio1 + ")";
        } else if (precio2 > precio1) {
           return "El producto con mayor precio de venta es: " 
           + p2.getDescripcion() + " ($" + precio2 + ")";
        } else {
           return "Ambos productos tienen el mismo precio de venta ($" + precio1 + ")";
        }

    }
}
```
---

## Código fuente del programa Producto

```java
package ACT3_POO;

// Declaro la clase Producto
public class Producto {

    // Declaro el atributo código como privado para proteger el dato
    private String codigo;

    // Declaro el atributo tipo para indicar qué tipo de producto es
    private String tipo;

    // Declaro el atributo descripción para detallar el producto
    private String descripcion;

    // Declaro el atributo costo para guardar el precio base del producto
    private Double costo;

    // Declaro el atributo impuesto para guardar el porcentaje de impuesto
    private Double impuesto;

    // Método get para obtener el código del producto
    public String getCodigo() {
        return codigo;
    }

    // Método get para obtener el tipo del producto
    public String getTipo() {
        return tipo;
    }

    // Método get para obtener la descripción del producto
    public String getDescripcion() {
        return descripcion;
    }

    // Método get para obtener el costo del producto
    public Double getCosto() {
        return costo;
    }

    // Método get para obtener el impuesto del producto
    public Double getImpuesto() {
        return impuesto;
    }

    // Método set para asignar el código del producto
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    // Método set para asignar el tipo del producto
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Método set para asignar la descripción del producto
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Método set para asignar el costo del producto
    public void setCosto(Double costo) {
        this.costo = costo;
    }

    // Método set para asignar el impuesto del producto
    public void setImpuesto(Double impuesto) {
        this.impuesto = impuesto;
    }

    // Método para mostrar todos los datos del producto en pantalla
    public void muestraProducto() {

        // Muestro el código del producto
        System.out.println("Código: " + codigo);

        // Muestro el tipo del producto
        System.out.println("Tipo: " + tipo);

        // Muestro la descripción del producto
        System.out.println("Descripción: " + descripcion);

        // Muestro el costo base del producto
        System.out.println("Costo: $" + costo);

        // Muestro el porcentaje de impuesto
        System.out.println("Impuesto: " + impuesto + "%");
    }

    // Método que calcula y regresa el precio de venta final del producto
    public double calcularPrecio(double utilidad) {

        // Calculo el precio sumando el porcentaje de utilidad al costo
        double precioConUtilidad = costo + (costo * utilidad / 100);

        // Calculo el precio final sumando el impuesto
        double precioFinal = precioConUtilidad + (precioConUtilidad * impuesto / 100);

        // Regreso el precio final calculado
        return precioFinal;
    }
}
```
---
## Evidencia de la ejecución del programa

En este apartado presento evidencias de las salidas de mi programa, donde se puede observar cómo funciona el sistema al momento de ejecutarse. A través de estas capturas muestro los resultados que el programa genera en pantalla cuando utilizo cada una de las opciones del menú.

Estas evidencias me permiten comprobar que el programa realiza correctamente las funciones principales, como la captura de datos de los productos, el almacenamiento de la información, la visualización de los productos registrados y la comparación de precios de venta.

Además, las salidas del programa demuestran que el sistema interactúa correctamente con el usuario, mostrando mensajes claros y permitiendo navegar entre las opciones del menú sin necesidad de reiniciar el programa. De esta forma, se valida que el programa cumple con los objetivos planteados y que su funcionamiento es el esperado.

---
**Imagen 1: Comparación de precios de venta**

En esta imagen muestro cuando ejecuto la opción 3. Comparar precios de venta del menú principal.

Aquí el programa ya tiene registrados los productos con su costo y su porcentaje de impuesto. Yo hice que el sistema calcule automáticamente el precio de venta de cada producto sumando el impuesto al costo.

Después, el programa compara los precios de venta de todos los productos y muestra cuál es el más alto. En este caso, el sistema indica que el producto con mayor precio de venta es Fabuloso, junto con su precio final ya calculado.

Al final, el sistema me pregunta si deseo regresar al menú, lo que confirma que el programa funciona en un ciclo y permite seguir usando las opciones sin tener que reiniciar el programa.

![Imagen 1.](Imagenes_Salidas_del_programa/Imagen1_salida.png)
---
**Imagen 2: Captura y visualización de productos**

En esta imagen muestro el proceso donde uso la opción 1. Capturar datos de los productos.

Aquí yo ingreso manualmente los datos de cada producto, como el código, el tipo, la descripción, el costo y el porcentaje de impuesto. El programa guarda correctamente la información de los dos productos que capturé: unos auriculares electrónicos y un producto de limpieza (Fabuloso).

Después, regreso al menú principal y selecciono la opción 2. Mostrar productos. El sistema entonces me muestra en pantalla toda la información de cada producto, lo que me permite verificar que los datos se guardaron correctamente.

Esta imagen demuestra que mi programa puede capturar, guardar y mostrar los datos de los productos de forma correcta.

![Imagen 2.](Imagenes_Salidas_del_programa/Imagen2_salida.png)
---

## Conclusión final

El programa desarrollado cumple con todos los puntos indicados en la actividad. Está correctamente estructurado, funciona de manera adecuada y se encuentra completamente documentado. Este README refleja el proceso completo de desarrollo y el aprendizaje obtenido durante la realización de la actividad.

