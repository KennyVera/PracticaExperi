package com.example.practicaexpo.soap;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Endpoint
public class TaxServiceImpl {

    private static final String NAMESPACE = "http://uteq.edu.ec/tax";

    @PayloadRoot(namespace = NAMESPACE, localPart = "TaxCalculationRequest")
    @ResponsePayload
    public TaxCalculationResponse calcularImpuesto(@RequestPayload TaxCalculationRequest request) {

        BigDecimal base = request.getMontoBase();
        String tipo = request.getTipoImpuesto().toUpperCase();

        BigDecimal tasa;
        String desc;
        switch (tipo) {
            case "IVA":
                tasa = new BigDecimal("0.15");
                desc = "Impuesto al Valor Agregado (15%)";
                break;
            case "IR":
                tasa = new BigDecimal("0.25");
                desc = "Impuesto a la Renta (25%)";
                break;
            case "ICE":
                tasa = new BigDecimal("0.10");
                desc = "Impuesto a Consumos Especiales (10%)";
                break;
            default:
                throw new IllegalArgumentException("Tipo de impuesto no reconocido: " + tipo);
        }

        BigDecimal impuesto = base.multiply(tasa).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total    = base.add(impuesto).setScale(2, RoundingMode.HALF_UP);

        TaxCalculationResponse response = new TaxCalculationResponse();
        response.setMontoImpuesto(impuesto);
        response.setMontoTotal(total);
        response.setDescripcion(desc);
        return response;
    }
}