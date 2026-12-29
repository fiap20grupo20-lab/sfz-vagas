package br.com.sfzvagas.controller;

import br.com.sfzvagas.model.HealthResponse;
import br.com.sfzvagas.service.HealthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Health", description = "Status da aplicação")
public class HealthController {

    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping("/health")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Verifica se o servidor está disponível")
    public HealthResponse health() {
        return healthService.getStatus();
    }
}
