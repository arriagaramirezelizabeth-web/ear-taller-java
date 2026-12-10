package mx.taller.cuentas.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.api.model.Cuenta;
import mx.taller.cuentas.service.CuentaService;

import mx.taller.cuentas.api.repository.CuentaRepository;
import mx.taller.cuentas.service.NumeroCuentaService;

import mx.taller.cuentas.api.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.api.exception.CuentaConSaldoException;

/**
 * Material base del módulo 6: esqueleto. Cada método se construye con una
 * prueba primero; las dependencias y el constructor llegan con la primera.
 */
@Service
public class CuentaServiceImpl implements CuentaService {
    private final CuentaRepository cuentaRepository;
    private final NumeroCuentaService numeroCuentaService;
    //Contructor 
    public CuentaServiceImpl(
        CuentaRepository cuentaRepository,
        NumeroCuentaService numeroCuentaService) {

        this.cuentaRepository = cuentaRepository;
        this.numeroCuentaService = numeroCuentaService;
    }
    //Modifica 
    @Override
    public Cuenta abrir(String titular, BigDecimal saldoInicial) {
        String numero = numeroCuentaService.siguiente();
        Cuenta cuenta = new Cuenta(numero, titular, saldoInicial);
        return cuentaRepository.save(cuenta);
    }
    //Prueba 2 
    @Override
    public Cuenta consultar(Long id) {
        //throw new UnsupportedOperationException("Pendiente: consultar");
        return cuentaRepository.findById(id)
        .orElseThrow(() -> new CuentaNoEncontradaException(id)); //MODIFICACION PRUEBA 3 

    }

    @Override
    public List<Cuenta> listar() {
       // throw new UnsupportedOperationException("Pendiente: listar"); 
        return cuentaRepository.findAll();
    }
    

    @Override
    public Cuenta actualizarTitular(Long id, String titular) {
        //throw new UnsupportedOperationException("Pendiente: actualizarTitular");
        // return consultar(id); //MODIFICACION PRUEBA 5
        //Modificacion prueba 6
        Cuenta cuenta = consultar(id);
        cuenta.actualizarTitular(titular);
        return cuentaRepository.save(cuenta);
    }

    @Override
    public void cerrar(Long id) {
        //throw new UnsupportedOperationException("Pendiente: cerrar"); //desde base
           Cuenta cuenta = consultar(id); //añadido en P7 y modificado p9 
           //if añadido en p9
           if (cuenta.getSaldo().compareTo(BigDecimal.ZERO) > 0) {
            throw new CuentaConSaldoException(
                "No se puede cerrar una cuenta con saldo");
            }
        cuentaRepository.deleteById(id);//agregado en P8
    }
    

}
