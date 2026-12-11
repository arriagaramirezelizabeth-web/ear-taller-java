package mx.taller.cuentas.service;

import java.util.List;
import mx.taller.cuentas.api.model.Sucursal;

// Define las operaciones del servicio
public interface SucursalService {

    Sucursal crear(String clave, String nombre, String ciudad);

    Sucursal buscarPorId(Long id);

    List<Sucursal> listar();

    Sucursal actualizar(Long id, String nombre, String ciudad);

    void eliminar(Long id);
}