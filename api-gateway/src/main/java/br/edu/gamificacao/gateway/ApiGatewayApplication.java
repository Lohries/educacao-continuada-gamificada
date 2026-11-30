package br.edu.gamificacao.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * API Gateway da AF (ADR-007): ponto unico de entrada do front-end.
 * Roteia cada prefixo de URL para o container dono da capacidade,
 * centraliza CORS e propaga um identificador de requisicao.
 */
@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
