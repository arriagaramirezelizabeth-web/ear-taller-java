// Este mapper se encarga de traducir nuestras excepciones de Java a respuestas HTTP
package mx.taller.cuentas.api.exception.mapper;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import mx.taller.cuentas.api.dto.ErrorDto;
import mx.taller.cuentas.api.exception.RecursoNoEncontradoException;

@Provider
public class RecursoNoEncontradoExceptionMapper
        implements ExceptionMapper<RecursoNoEncontradoException> {

    @Override
    public Response toResponse(RecursoNoEncontradoException ex) {

        return Response.status(Response.Status.NOT_FOUND)
            .type(MediaType.APPLICATION_JSON)
            .entity(new ErrorDto("NO_ENCONTRADO", ex.getMessage()))
            .build();
    }
}