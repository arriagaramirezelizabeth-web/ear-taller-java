package mx.taller.cuentas.api.resource;

import java.net.URI;
import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import mx.taller.cuentas.api.model.Sucursal;
import mx.taller.cuentas.api.dto.SucursalRequestDto;
import mx.taller.cuentas.service.SucursalService;

@Component
@Path("/sucursales")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SucursalResource {

    private final SucursalService sucursalService;

    // Inyectamos el servicio por constructor
    public SucursalResource(SucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    // GET: listar todas las sucursales
    @GET
    public List<Sucursal> listar() {
        return sucursalService.listar();
    }

    // GET: consultar una sucursal por ID
    @GET
    @Path("/{id}")
    public Response consultar(@PathParam("id") Long id) {

        return Response.ok(sucursalService.buscarPorId(id))
            .build();
    }

    // POST: crear una sucursal
    @POST
    public Response crear(SucursalRequestDto dto) {

        Sucursal sucursal = sucursalService.crear(
            dto.getClave(),
            dto.getNombre(),
            dto.getCiudad());

        return Response.created(
            URI.create("/sucursales/" + sucursal.getId()))
            .entity(sucursal)
            .build();
    }

    // PUT: actualizar nombre y ciudad
    @PUT
    @Path("/{id}")
    public Response actualizar(
            @PathParam("id") Long id,
            SucursalRequestDto dto) {

        Sucursal sucursal = sucursalService.actualizar(
            id, dto.getNombre(), dto.getCiudad());

        return Response.ok(sucursal).build();
    }

    // DELETE: eliminar una sucursal
    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {

        sucursalService.eliminar(id);

        return Response.noContent().build();
    }
}