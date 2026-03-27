/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

/**
 *
 * @author javie
 */
@ApplicationScoped
public class DataLoader {

    @PostConstruct
    void init() {
        Producto p1 = new Producto();
        p1.nombre = "Laptop Gaming";
        p1.precio = 1500;
        p1.stock = 5;
        p1.persist();

        Producto p2 = new Producto();
        p2.nombre = "Mouse";
        p2.precio = 25;
        p2.stock = 0;
        p2.persist();
    }
}