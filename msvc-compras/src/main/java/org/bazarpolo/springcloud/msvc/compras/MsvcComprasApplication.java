package org.bazarpolo.springcloud.msvc.compras;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MsvcComprasApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvcComprasApplication.class, args);
	}

}
