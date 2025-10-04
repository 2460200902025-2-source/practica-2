 public class InventarioEstatico {
    private String nombre;
    private double precio;

    public InventarioEstatico(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // Arreglo estático de productos
    static InventarioEstatico[] productos = new InventarioEstatico[3];

    public static void main(String[] args) {
        System.out.println("--- MODO SEMI-ESTÁTICO DE INVENTARIO ---");

        productos[0] = new InventarioEstatico("Teclado", 25.99);
        productos[1] = new InventarioEstatico("Mouse", 12.50);
        productos[2] = new InventarioEstatico("Monitor", 150.00); // creado sin variable específica

        for (int i = 0; i < productos.length; i++) {
            if (productos[i] != null) {
                System.out.println("Producto " + (i + 1) + ": " + productos[i].getNombre() + 
                                   " ($" + productos[i].getPrecio() + ")");
            }
        }

        // Eliminar referencia de productos[1]
        InventarioEstatico productoTemporal = productos[1];
        productos[1] = null;

        System.out.println("\nProducto temporalmente guardado: " + 
                            productoTemporal.getNombre() + " ($" + productoTemporal.getPrecio() + ")");
    }
}
 
