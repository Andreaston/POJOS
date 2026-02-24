package org.example.Entidades;

import jakarta.persistence.*;

import java.text.DecimalFormat;
import java.util.Set;

@Entity
@Table(name = "Producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nombre;
    private double precio;

    @OneToMany
    @JoinColumn(name = "pedido")
    private Set<Pedido_producto> pedidoProductos;

    @ManyToMany(mappedBy = "productos")
    private Set<Categoria> categorias;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Set<Pedido_producto> getPedidoProductos() {
        return pedidoProductos;
    }

    public void setPedidoProductos(Set<Pedido_producto> pedidoProductos) {
        this.pedidoProductos = pedidoProductos;
    }

    public Set<Categoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(Set<Categoria> categorias) {
        this.categorias = categorias;
    }
}
