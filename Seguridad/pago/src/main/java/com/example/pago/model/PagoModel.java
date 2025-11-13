package com.example.pago.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "articulo")

public class PagoModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idarticulo")
    private Integer idarticulo;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "precio")
    private double precio;

    public Integer getIdArticulo(){
        return idarticulo;
    }

    public void setIdArticulo(Integer idarticulo){
        this.idarticulo = idarticulo;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public double getPrecio(){
        return precio;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }


}
