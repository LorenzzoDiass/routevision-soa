package br.com.routevision.service;

import org.springframework.stereotype.Service;

@Service
public class TrafficService {

    public Integer obterNivelTrafego(String destino) {
        if (destino.toLowerCase().contains("santo andré")) {
            return 85;
        }

        if (destino.toLowerCase().contains("são paulo")) {
            return 75;
        }

        return 40;
    }
}