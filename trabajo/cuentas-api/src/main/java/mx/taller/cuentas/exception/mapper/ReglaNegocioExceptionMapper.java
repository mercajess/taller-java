package mx.taller.cuentas.exception.mapper;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import mx.taller.cuentas.dto.ErrorDto;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.ReglaNegocioException;

@Provider
public class ReglaNegocioExceptionMapper implements ExceptionMapper<ReglaNegocioException> {

    @Override
    public Response toResponse(ReglaNegocioException ex) {
        int status = (ex instanceof DatoInvalidoException) ? 400 : 409;
        return Response.status(status)
            .type(MediaType.APPLICATION_JSON)
            .entity(new ErrorDto(ErrorDto.codigoDe(ex), ex.getMessage()))
            .build();
    }
}
