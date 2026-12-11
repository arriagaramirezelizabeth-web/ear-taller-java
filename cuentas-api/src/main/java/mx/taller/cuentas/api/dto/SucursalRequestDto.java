package mx.taller.cuentas.api.dto;

import lombok.Getter;
import lombok.Setter;

// Recibe los datos enviados desde Bruno
@Getter
@Setter
public class SucursalRequestDto {

    private String clave;
    private String nombre;
    private String ciudad;
}