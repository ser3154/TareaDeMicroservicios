/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicios;


import entidades.Producto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/productos")
@Produces(MediaType.APPLICATION_JSON)
public class ProductoResource {

    @GET
    @Path("/{id}")
    public Producto getProducto(@PathParam("id") Long id) {
        return Producto.findById(id);
    }
}