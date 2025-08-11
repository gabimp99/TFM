package es.upm.tfm;

import es.upm.tfm.models.config.MapperConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import(MapperConfig.class)
@EntityScan("es.upm.tfm")
public class TfmApplication {

	public static void main(String[] args) {
		SpringApplication.run(TfmApplication.class, args);
	}

}
