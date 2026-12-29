package br.com.sfzvagas.service;

import br.com.sfzvagas.model.HealthResponse;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public HealthResponse getStatus() {
        return new HealthResponse("UP");
    }
}
