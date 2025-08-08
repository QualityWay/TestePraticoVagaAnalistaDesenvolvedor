package br.com.lecom.testepraticovagaanalistadesenvolvedor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import com.lecom.workflow.vo.IntegracaoVO;
import br.com.lecom.atos.servicos.annotation.Execution;
import br.com.lecom.atos.servicos.annotation.IntegrationModule;
import br.com.lecom.atos.servicos.annotation.Version;

@Component
@IntegrationModule("Testepraticovagaanalistadesenvolvedor")
@Version({ 1, 0, 0 })
public class Testepraticovagaanalistadesenvolvedor {

	private static final Logger LOGGER = LoggerFactory.getLogger(Testepraticovagaanalistadesenvolvedor.class);

	@Execution
	public String execute(IntegracaoVO integracaoVO) {
		LOGGER.debug("Running integration");
		return "0";
	}

}