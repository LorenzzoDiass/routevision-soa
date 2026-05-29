package br.com.routevision.service;

import org.springframework.stereotype.Service;

@Service
public class AlertService implements IAlertService {

    @Override
    public String gerarAlerta(String nivelRisco) {

        if (nivelRisco.equals("CRITICO")) {
            return "Alerta crítico: entrega com alto risco operacional. Recomendamos revisar a rota imediatamente.";
        }

        if (nivelRisco.equals("ALTO")) {
            return "Alerta alto: entrega exige atenção devido às condições de clima, trânsito ou horário.";
        }

        if (nivelRisco.equals("MEDIO")) {
            return "Alerta médio: entrega possui alguns fatores de risco monitorados.";
        }

        return "Entrega com baixo risco operacional.";
    }
}