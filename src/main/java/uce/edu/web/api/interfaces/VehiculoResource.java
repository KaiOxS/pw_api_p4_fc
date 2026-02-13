package uce.edu.web.api.interfaces;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.web.api.application.VehiculoService;
import uce.edu.web.api.domain.Vehiculo;

@Path("/vehiculos")
public class VehiculoResource {

    @Inject
    private VehiculoService vehiculoService;

    @POST
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response crear(Vehiculo vehiculo) {
        this.vehiculoService.crear(vehiculo);
        return Response.ok().build();
    }

}
