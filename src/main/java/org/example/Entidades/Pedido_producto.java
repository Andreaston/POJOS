package org.example.Entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "Pedido_producto")
public class Pedido_producto {

    @Id
    @ManyToOne
    @JoinColumn(name = "pedido_id") //Son las tablas de la BBDD con las FKs
    private Pedido pedido;

    @Id
    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    private int cantidad;


    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
