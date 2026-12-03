package mx.taller.cuentas.api;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@SpringBootApplication
@SpringBootApplication(scanBasePackages = "mx.taller.cuentas")
public class CuentasApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CuentasApiApplication.class, args);
	}

}
