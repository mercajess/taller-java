package mx.taller.cuentas.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import mx.taller.cuentas.exception.mapper.RecursoNoEncontradoExceptionMapper;
import mx.taller.cuentas.exception.mapper.ReglaNegocioExceptionMapper;
import mx.taller.cuentas.resource.CuentaResource;
import mx.taller.cuentas.resource.TarjetaResource;

@Configuration
public class JerseyConfig {

    @Bean
    public ResourceConfig resourceConfig() {
        ResourceConfig config = new ResourceConfig();
        config.register(CuentaResource.class);
        config.register(TarjetaResource.class);
        config.register(RecursoNoEncontradoExceptionMapper.class);
        config.register(ReglaNegocioExceptionMapper.class);
        return config;
    }
}
