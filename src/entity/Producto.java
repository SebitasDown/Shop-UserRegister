package entity;

import java.math.BigDecimal;

public class Producto {
    private int id_producto;
    private String nameProducto;
    private BigDecimal precio;
    private int stock;


    public Producto(String nameProducto, int id_producto, BigDecimal precio, int stock) {
        this.nameProducto = nameProducto;
        this.id_producto = id_producto;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNameProducto() {
        return nameProducto;
    }

    public void setNameProducto(String nameProducto) {
        this.nameProducto = nameProducto;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Producto: " +
                " identificador Producto: " + id_producto +
                " nombre: " + nameProducto + '\'' +
                " Precio: " + precio +
                " Stock: " + stock ;
    }
}
