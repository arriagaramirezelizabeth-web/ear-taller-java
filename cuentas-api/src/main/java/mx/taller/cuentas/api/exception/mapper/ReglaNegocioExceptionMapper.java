package mx.taller.cuentas.api.exception.mapper;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import mx.taller.cuentas.api.dto.ErrorDto;
import mx.taller.cuentas.api.exception.DatoInvalidoException;
import mx.taller.cuentas.api.exception.ReglaNegocioException;

@Provider
public class ReglaNegocioExceptionMapper
        implements ExceptionMapper<ReglaNegocioException> {

    @Override
    public Response toResponse(ReglaNegocioException ex) {

        Response.Status status;

        if (ex instanceof DatoInvalidoException) {
            status = Response.Status.BAD_REQUEST;
        } else {
            status = Response.Status.CONFLICT;
        }

        return Response.status(status)
            .type(MediaType.APPLICATION_JSON)
            .entity(new ErrorDto(
                ErrorDto.codigoDe(ex),
                ex.getMessage()))
            .build();
    }
}