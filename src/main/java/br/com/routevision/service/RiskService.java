package br.com.routevision.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import br.com.routevision.exception.RiscoOperacionalException;

@Service
public class RiskService {

    public String calcularRisco(Double distanciaKm,
                                Integer nivelChuva,
                                Integer nivelTrafego,
                                LocalDateTime dataHoraSaida) {

        if (distanciaKm < 0) {
            throw new RiscoOperacionalException("A distância não pode ser negativa.");
        }

        int pontuacao = 0;

        if (distanciaKm > 30) {
            pontuacao += 1;
        }

        if (nivelChuva > 60) {
            pontuacao += 2;
        }

        if (nivelTrafego > 70) {
            pontuacao += 2;
        }

        if (dataHoraSaida.getHour() >= 17 && dataHoraSaida.getHour() <= 20) {
            pontuacao += 1;
        }

        if (pontuacao >= 5) {
            return "CRITICO";
        }

        if (pontuacao >= 4) {
            return "ALTO";
        }

        if (pontuacao >= 2) {
            return "MEDIO";
        }

        return "BAIXO";
    }
}