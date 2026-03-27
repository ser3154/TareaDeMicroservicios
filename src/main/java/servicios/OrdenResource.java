/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicios;

import entidades.Producto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


/**
 *
 * @author javie
 */
@Path("/orden")
@Produces(MediaType.TEXT_PLAIN)
public class OrdenResource {

    @GET
    @Path("/{id}")
    public String crearOrden(@PathParam("id") Long id) {

        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8081/productos/" + id))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            String body = response.body();

            if (body.contains("stock\":0")) {
                return "Sin stock para el producto " + id;
            }

            return "Orden creada con producto: " + body;

        } catch (Exception e) {
            return "Error al conectar con producto-service";
        }
    }
}