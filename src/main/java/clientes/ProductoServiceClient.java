/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clientes;


import entidades.Producto;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
/**
 *
 * @author Serva
 */
@RegisterRestClient(configKey = "producto-service")
@Path("/productos")
@Produces(MediaType.APPLICATION_JSON)
public interface ProductoServiceClient {

    @GET
    @Path("/{id}")
    Producto getById(@PathParam("id") Long id);
}
