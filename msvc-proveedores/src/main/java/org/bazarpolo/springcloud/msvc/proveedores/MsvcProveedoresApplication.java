package org.bazarpolo.springcloud.msvc.proveedores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MsvcProveedoresApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvcProveedoresApplication.class, args);
	}

}
