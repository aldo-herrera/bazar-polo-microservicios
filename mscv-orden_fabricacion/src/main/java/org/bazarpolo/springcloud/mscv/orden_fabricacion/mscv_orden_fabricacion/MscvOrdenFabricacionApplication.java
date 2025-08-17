package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MscvOrdenFabricacionApplication {

	public static void main(String[] args) {
		SpringApplication.run(MscvOrdenFabricacionApplication.class, args);
	}

}
