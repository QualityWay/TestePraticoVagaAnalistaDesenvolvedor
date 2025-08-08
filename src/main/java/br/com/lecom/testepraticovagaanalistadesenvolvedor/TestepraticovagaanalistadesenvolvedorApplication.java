package br.com.lecom.testepraticovagaanalistadesenvolvedor;

import com.lecom.workflow.vo.IntegracaoVO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TestepraticovagaanalistadesenvolvedorApplication implements CommandLineRunner {

	@Autowired
	private Testepraticovagaanalistadesenvolvedor testepraticovagaanalistadesenvolvedor;

	public static void main(String[] args) {
		SpringApplication.run(TestepraticovagaanalistadesenvolvedorApplication.class, "--spring.profiles.active=test");
	}

	@Override
	public void run(String... args) throws Exception {
		testepraticovagaanalistadesenvolvedor.execute(new IntegracaoVO());
	}
}