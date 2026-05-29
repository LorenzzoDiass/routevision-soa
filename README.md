# RouteVision SOA

## 📌 Sobre o Projeto

O RouteVision SOA é uma API REST desenvolvida em Java com Spring Boot para análise de risco operacional em entregas logísticas.

A solução foi criada para a Global Solution FIAP e utiliza uma arquitetura orientada a serviços (SOA), separando responsabilidades em diferentes serviços especializados para análise climática, análise de tráfego, cálculo de risco e geração de alertas operacionais.

O objetivo é auxiliar empresas de logística a tomarem decisões mais eficientes, reduzindo atrasos, custos operacionais e riscos durante o transporte de mercadorias.

---

## 🚀 Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring Web
* Swagger / OpenAPI
* Maven
* Eclipse IDE

---

## 🏗️ Arquitetura do Projeto

O sistema foi organizado em camadas para facilitar manutenção, reutilização e escalabilidade.

### Estrutura de Pastas

```text
controller
dto
exception
model
repository
service
```

---

## 📖 Conceitos Aplicados

### Programação Orientada a Objetos (POO)

* Encapsulamento
* Herança
* Polimorfismo
* Abstração

### Interfaces

* IAlertService

### Classe Abstrata

* Sensor

### Herança

* WeatherSensor extends Sensor
* TrafficSensor extends Sensor

### Polimorfismo

* Método coletarDados() sobrescrito nas classes filhas

### DTO

* EntregaDTO

### Tratamento de Exceções

* RiscoOperacionalException

### Data e Hora

* Utilização de LocalDateTime para controle de saídas das entregas

### Arquitetura SOA

O sistema foi dividido em serviços independentes:

* WeatherService
* TrafficService
* RiskService
* AlertService

Cada serviço possui uma responsabilidade específica, promovendo desacoplamento e reutilização de código.

---

## 🔄 Fluxo da Solução

```text
Cliente
   ↓
RouteVisionController
   ↓
WeatherService
TrafficService
   ↓
RiskService
   ↓
AlertService
   ↓
Resposta JSON
```

---

## 🌐 Endpoints Disponíveis

### Verificar Status da API

```http
GET /api/routevision/status
```

### Exemplo de Retorno

```json
{
  "sistema": "RouteVision SOA",
  "status": "Online",
  "versao": "1.0"
}
```

---

### Analisar Entrega

```http
POST /api/routevision/analisar
```

### Exemplo de Requisição

```json
{
  "origem": "Centro de Distribuição São Paulo",
  "destino": "Cliente - Santo André",
  "distanciaKm": 45,
  "dataHoraSaida": "2026-06-09T18:30:00",
  "status": "EM_ROTA"
}
```

### Exemplo de Resposta

```json
{
  "destino": "Cliente - Santo André",
  "chuva": 80,
  "trafego": 85,
  "risco": "CRITICO",
  "mensagem": "Alerta crítico: entrega com alto risco operacional. Recomendamos revisar a rota imediatamente."
}
```

---

## 🚨 Tratamento de Exceções

O sistema possui tratamento de exceções customizadas para garantir que erros operacionais sejam tratados adequadamente.

### Exemplo

```json
{
  "timestamp": "2026-05-29T00:00:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "A distância não pode ser negativa."
}
```

---

## 📊 Diagrama de Fluxo

<img width="1920" height="1080" alt="Cliente" src="https://github.com/user-attachments/assets/e14b612a-e573-4dd8-aa09-f9fa46f8af26" />


---

## 🖼️ Evidências de Execução

### Swagger

<img width="1343" height="675" alt="swagger" src="https://github.com/user-attachments/assets/5cbfd8db-a8da-4e54-bca5-6e54704e1959" />


### Endpoint GET Funcionando

<img width="709" height="551" alt="get-funcionando" src="https://github.com/user-attachments/assets/5cdb69c7-fc9c-48a3-9af4-2081d0a79149" />


### Endpoint POST Funcionando

<img width="1100" height="636" alt="post-funcionando" src="https://github.com/user-attachments/assets/7ad8f62a-ff2d-4a8b-9f57-f6945ebd2c49" />


### Tratamento de Exceção

<img width="1319" height="552" alt="exception" src="https://github.com/user-attachments/assets/47ef3b16-cd22-4447-8f11-c44808e9d86e" />


### Estrutura do Projeto

<img width="322" height="578" alt="estrutura" src="https://github.com/user-attachments/assets/8865eb5e-6219-4098-9b39-c3d4468b2d09" />


### Spring Boot Executando

<img width="1005" height="527" alt="springboot-executando" src="https://github.com/user-attachments/assets/a75d8532-e5df-4acf-affc-df3337ea931d" />


---

## 🎯 Objetivo Acadêmico

Projeto desenvolvido para a Global Solution, aplicando conceitos de Arquitetura Orientada a Serviços (SOA), Programação Orientada a Objetos (POO), APIs REST, tratamento de exceções, interfaces, herança, polimorfismo e organização em camadas.

---

## 👥 Integrantes

| Nome                      | RM       |
| ------------------------- | -------- |
| Lorenzzo Vendruscolo Dias | RM558305 |
| Gabriel Martins Vannucci  | RM556883 |
| Miguel Marques Lourenço   | RM555426 |
| Pedro Henrique Ferronato  | RM554757 |
| Athos Rodrigues Alves     | RM555515 |

---

## 👨‍💻 Disciplina

**Arquitetura Orientada a Serviços (SOA)**

**Global Solution 2026 - FIAP**
