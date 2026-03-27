package br.com.ticketflowbackend.api.healthcheck;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

@Component("keycloak")
public class HealthcheckKeycloak implements HealthIndicator {

    private final String keycloakHealthUri;

    public HealthcheckKeycloak(@Value("${keycloak.health-uri}") String keycloakHealthUri) {
        this.keycloakHealthUri = keycloakHealthUri;
    }

    @Override
    public Health health() {
        try {
            HttpURLConnection conexao = abrirConexao(keycloakHealthUri);
            int statusHttp = conexao.getResponseCode();

            if (statusHttp >= 200 && statusHttp < 400) {
                return Health.up()
                        .withDetail("servico", "keycloak")
                        .withDetail("uri", keycloakHealthUri)
                        .withDetail("statusHttp", statusHttp)
                        .build();
            }

            return Health.down()
                    .withDetail("servico", "keycloak")
                    .withDetail("uri", keycloakHealthUri)
                    .withDetail("statusHttp", statusHttp)
                    .build();
        } catch (Exception ex) {
            return Health.down(ex)
                    .withDetail("servico", "keycloak")
                    .withDetail("uri", keycloakHealthUri)
                    .build();
        }
    }

    private HttpURLConnection abrirConexao(String uri) throws IOException {
        URL url = URI.create(uri).toURL();
        HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
        conexao.setRequestMethod("GET");
        conexao.setConnectTimeout(3000);
        conexao.setReadTimeout(3000);
        return conexao;
    }
}
