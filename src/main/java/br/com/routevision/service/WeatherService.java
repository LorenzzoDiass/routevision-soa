package br.com.routevision.service;

import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    public Integer obterNivelChuva(String destino) {
        if (destino.toLowerCase().contains("santo andré")) {
            return 80;
        }

        if (destino.toLowerCase().contains("são paulo")) {
            return 60;
        }

        return 30;
    }
}