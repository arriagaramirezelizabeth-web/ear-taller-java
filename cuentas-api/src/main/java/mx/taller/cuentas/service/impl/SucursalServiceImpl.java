package mx.taller.cuentas.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.api.model.Sucursal;
import mx.taller.cuentas.api.repository.SucursalRepository;
import mx.taller.cuentas.api.exception.ClaveDuplicadaException;
import mx.taller.cuentas.api.exception.SucursalNoEncontradaException;
import mx.taller.cuentas.service.SucursalService;

@Service
public class SucursalServiceImpl implements SucursalService {

    private final SucursalRepository sucursalRepository;

    // Inyectamos el repositorio
    public SucursalServiceImpl(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    // Crear una sucursal y validar que su clave sea unica
    @Override
    public Sucursal crear(String clave, String nombre, String ciudad) {

        if (sucursalRepository.findByClave(clave).isPresent()) {
            throw new ClaveDuplicadaException(
                "Ya existe una sucursal con clave " + clave);
        }

        Sucursal sucursal = new Sucursal(clave, nombre, ciudad);

        return sucursalRepository.save(sucursal);
    }

    // Buscar una sucursal o lanzar excepcion
    @Override
    public Sucursal buscarPorId(Long id) {

        return sucursalRepository.findById(id)
            .orElseThrow(() -> new SucursalNoEncontradaException(id));
    }

    // Recuperar todas las sucursales
    @Override
    public List<Sucursal> listar() {

        return sucursalRepository.findAll();
    }

    // Actualizar nombre y ciudad sin cambiar la clave
    @Override
    public Sucursal actualizar(Long id, String nombre, String ciudad) {

        Sucursal sucursal = buscarPorId(id);

        sucursal.actualizar(nombre, ciudad);

        return sucursalRepository.save(sucursal);
    }

    // Comprobar que existe antes de eliminar
    @Override
    public void eliminar(Long id) {

        buscarPorId(id);

        sucursalRepository.deleteById(id);
    }
}