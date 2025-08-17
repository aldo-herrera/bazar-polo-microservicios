package org.bazarpolo.springcloud.msvc.manualidades;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MscvManualidadesApplication {

    public static void main(String[] args) {
        SpringApplication.run(MscvManualidadesApplication.class, args);
    }

}
