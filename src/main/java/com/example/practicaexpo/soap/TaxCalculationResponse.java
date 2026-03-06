package com.example.practicaexpo.soap;

import jakarta.xml.bind.annotation.*;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "montoImpuesto", "montoTotal", "descripcion" })
@XmlRootElement(name = "TaxCalculationResponse", namespace = "http://uteq.edu.ec/tax")
public class TaxCalculationResponse {

    @XmlElement(required = true)
    private BigDecimal montoImpuesto;

    @XmlElement(required = true)
    private BigDecimal montoTotal;

    @XmlElement(required = true)
    private String descripcion;

    // Getters y Setters
    public BigDecimal getMontoImpuesto() { return montoImpuesto; }
    public void setMontoImpuesto(BigDecimal montoImpuesto) { this.montoImpuesto = montoImpuesto; }

    public BigDecimal getMontoTotal() { return montoTotal; }
    public void setMontoTotal(BigDecimal montoTotal) { this.montoTotal = montoTotal; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}