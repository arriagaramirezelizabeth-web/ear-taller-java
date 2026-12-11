package mx.taller.cuentas.api.resource;

import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;

import mx.taller.cuentas.api.model.Cuenta;
import mx.taller.cuentas.service.CuentaService;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import jakarta.ws.rs.POST;
import mx.taller.cuentas.api.dto.CuentaRequestDto;
import mx.taller.cuentas.api.model.Cuenta;

import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;

@Component
@Path("/cuentas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CuentaResource {

    private final CuentaService cuentaService;

    public CuentaResource(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @GET
    public List<Cuenta> listar() {
        return cuentaService.listar();
    }

    // GET: consultar una cuenta por ID
    @GET
    @Path("/{id}")
    public Response consultar(@PathParam("id") Long id) {

        return Response.ok(cuentaService.consultar(id))
            .build();
    }

    // POST: abrir una cuenta
    @POST
    public Response abrir(CuentaRequestDto dto) {

        Cuenta cuenta = cuentaService.abrir(
         dto.getTitular(),
         dto.getSaldoInicial()
        );

        return Response.created(
            URI.create("/cuentas/" + cuenta.getId()))
            .entity(cuenta)
            .build();
    }
    // PUT: actualizar titular
    @PUT
    @Path("/{id}")
    public Response actualizarTitular(
          @PathParam("id") Long id,
          CuentaRequestDto dto) {

     Cuenta cuenta = cuentaService.actualizarTitular(
         id, dto.getTitular());

     return Response.ok(cuenta).build();
    }

    // DELETE: cerrar cuenta
    @DELETE
    @Path("/{id}")
    public Response cerrar(@PathParam("id") Long id) {

        cuentaService.cerrar(id);

        return Response.noContent().build();
    }
}