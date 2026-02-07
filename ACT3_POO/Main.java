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