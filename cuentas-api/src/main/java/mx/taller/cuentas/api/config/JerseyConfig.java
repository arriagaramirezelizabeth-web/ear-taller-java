package mx.taller.cuentas.api.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import mx.taller.cuentas.api.resource.CuentaResource;
import mx.taller.cuentas.api.exception.mapper.RecursoNoEncontradoExceptionMapper;
import mx.taller.cuentas.api.exception.mapper.ReglaNegocioExceptionMapper;

//AGREGADO POR EXAMEN
import mx.taller.cuentas.api.resource.SucursalResource;

//Esta clase se encarga de registrar nuestros recursos en Jersey para que puedan recibir peticiones HTTP
@Configuration
public class JerseyConfig {

    @Bean
    public ResourceConfig resourceConfig() {

        ResourceConfig config = new ResourceConfig();

        config.register(CuentaResource.class);
        config.register(SucursalResource.class);
        config.register(RecursoNoEncontradoExceptionMapper.class);
        config.register(ReglaNegocioExceptionMapper.class);
        
        return config;
    }
    
}