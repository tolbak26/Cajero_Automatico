package co.edu.umanizales.cajero_automatico;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"co.edu.umanizales.cajero_automatico", "co.edu.umanizales.people", "co.edu.umanizales.atm"})
public class CajeroAutomaticoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CajeroAutomaticoApplication.class, args);
	}

}
