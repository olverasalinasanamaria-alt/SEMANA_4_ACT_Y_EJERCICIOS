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
