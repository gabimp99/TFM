package es.upm.tfm.config;

import lombok.Value;
import okhttp3.mockwebserver.MockWebServer;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.Scope;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;


@TestConfiguration
@ActiveProfiles(profiles = {"localtest"})
@Profile("localtest")
public class TestConfig {

    @Bean
    public WebClient webClient(){

        HttpClient httpClient = HttpClient.create()
                .responseTimeout(Duration.ofSeconds(2));
        String port = "1111";
        return WebClient.builder()
                .baseUrl("http://" + server().getHostName() + ":" + port + "/")
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();
    }

    @Bean
    @Scope("prototype")
    public MockWebServer server(){
        return new MockWebServer();
    }
}
