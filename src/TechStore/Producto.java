package TechStore;

public class Producto {
    private static int contadorID;
    private int id;
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;

    public Producto(String nombre, String categoria, double precio, int stock){
        this.id=++contadorID;
        this.nombre= nombre;
        this.categoria= categoria;
        this.precio= precio;
        this.stock= stock;
    }

    public int getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return this.categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return this.stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format("""
                %n---Producto---
                ID: %d
                Nombre: %s
                Categoria: %s
                Precio: %.2f
                Stock: %d""",this.id,this.nombre,this.categoria,this.precio,this.stock);

    }
}
