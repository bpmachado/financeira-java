package br.com.bpmachado.instituicao.financeira;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication(scanBasePackages = "br.com.bpmachado.instituicao.financeira")
public class FinanceiraApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinanceiraApplication.class, args);
	}

}
