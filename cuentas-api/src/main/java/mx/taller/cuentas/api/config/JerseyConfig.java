package mx.taller.cuentas.api.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import mx.taller.cuentas.api.resource.CuentaResource;
import mx.taller.cuentas.api.exception.mapper.RecursoNoEncontradoExceptionMapper;

//Esta clase se encarga de registrar nuestros recursos en Jersey para que puedan recibir peticiones HTTP
@Configuration
public class JerseyConfig {

    @Bean
    public ResourceConfig resourceConfig() {

        ResourceConfig config = new ResourceConfig();

        config.register(CuentaResource.class);
        config.register(RecursoNoEncontradoExceptionMapper.class);

        return config;
    }
    
}