package br.edu.gamificacao.gateway;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

/**
 * Destino do circuit breaker de cada rota: quando um servico esta fora ou
 * lento, o gateway responde 503 com uma mensagem que o front-end mostra,
 * em vez de deixar a requisicao pendurada. Os outros servicos seguem normais.
 */
@RestController
public class FallbackController {

    @RequestMapping("/fallback/{servico}")
    public ResponseEntity<Map<String, Object>> indisponivel(@PathVariable String servico) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
                "status", 503,
                "servico", servico,
                "mensagem", "O servico '" + servico + "' esta temporariamente indisponivel. As demais funcoes continuam operando.",
                "timestamp", Instant.now().toString()));
    }
}
