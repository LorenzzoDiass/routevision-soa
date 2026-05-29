package br.com.routevision.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import br.com.routevision.dto.EntregaDTO;
import br.com.routevision.service.AlertService;
import br.com.routevision.service.RiskService;
import br.com.routevision.service.TrafficService;
import br.com.routevision.service.WeatherService;

@RestController
@RequestMapping("/api/routevision")
public class RouteVisionController {

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private TrafficService trafficService;

    @Autowired
    private RiskService riskService;

    @Autowired
    private AlertService alertService;

    @GetMapping("/status")
    public Map<String, String> status() {
        Map<String, String> resposta = new HashMap<>();

        resposta.put("sistema", "RouteVision SOA");
        resposta.put("status", "Online");
        resposta.put("versao", "1.0");

        return resposta;
    }

    @PostMapping("/analisar")
    public Map<String, Object> analisarEntrega(@RequestBody EntregaDTO entrega) {

        Integer nivelChuva = weatherService.obterNivelChuva(entrega.getDestino());

        Integer nivelTrafego = trafficService.obterNivelTrafego(entrega.getDestino());

        String nivelRisco = riskService.calcularRisco(
                entrega.getDistanciaKm(),
                nivelChuva,
                nivelTrafego,
                entrega.getDataHoraSaida());

        String alerta = alertService.gerarAlerta(nivelRisco);

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("destino", entrega.getDestino());
        resposta.put("chuva", nivelChuva);
        resposta.put("trafego", nivelTrafego);
        resposta.put("risco", nivelRisco);
        resposta.put("mensagem", alerta);

        return resposta;
    }
}