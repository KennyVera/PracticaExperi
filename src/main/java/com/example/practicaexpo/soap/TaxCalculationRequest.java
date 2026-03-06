package com.example.practicaexpo.soap;

import jakarta.xml.bind.annotation.*;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "montoBase", "tipoImpuesto" })
@XmlRootElement(name = "TaxCalculationRequest", namespace = "http://uteq.edu.ec/tax")
public class TaxCalculationRequest {

    @XmlElement(required = true)
    private BigDecimal montoBase;

    @XmlElement(required = true)
    private String tipoImpuesto;

    // Getters y Setters
    public BigDecimal getMontoBase() { return montoBase; }
    public void setMontoBase(BigDecimal montoBase) { this.montoBase = montoBase; }

    public String getTipoImpuesto() { return tipoImpuesto; }
    public void setTipoImpuesto(String tipoImpuesto) { this.tipoImpuesto = tipoImpuesto; }
}