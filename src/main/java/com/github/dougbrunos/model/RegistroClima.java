package com.github.dougbrunos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RegistroClima {

    @JsonIgnore
    private long id;

    @JsonProperty("temp")
    private double temperatura;

    @JsonProperty("humidity")
    private int umidade;

    @JsonProperty("description")
    private String descricaoClima;

    @JsonIgnore
    private LocalDate dataConsulta = LocalDate.now();

    @JsonIgnore
    private long cidadeId;

    public RegistroClima() {
    }

    public RegistroClima(int id, double temperatura, int umidade, String descricaoClima, LocalDate dataConsulta, int cidadeId) {
        this.id = id;
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.descricaoClima = descricaoClima;
        this.dataConsulta = dataConsulta;
        this.cidadeId = cidadeId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public int getUmidade() {
        return umidade;
    }

    public void setUmidade(int umidade) {
        this.umidade = umidade;
    }

    public String getDescricaoClima() {
        return descricaoClima;
    }

    public void setDescricaoClima(String descricaoClima) {
        this.descricaoClima = descricaoClima;
    }

    public LocalDate getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDate dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    public long getCidadeId() {
        return cidadeId;
    }

    public void setCidadeId(long cidadeId) {
        this.cidadeId = cidadeId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RegistroClima that = (RegistroClima) o;
        return id == that.id && Double.compare(temperatura, that.temperatura) == 0 && umidade == that.umidade && cidadeId == that.cidadeId && Objects.equals(descricaoClima, that.descricaoClima) && Objects.equals(dataConsulta, that.dataConsulta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, temperatura, umidade, descricaoClima, dataConsulta, cidadeId);
    }

    @Override
    public String toString() {
        return "RegistroClima{" +
                "id=" + id +
                ", temperatura=" + temperatura +
                ", umidade=" + umidade +
                ", descricaoClima='" + descricaoClima + '\'' +
                ", dataConsulta=" + dataConsulta +
                ", cidadeId=" + cidadeId +
                '}';
    }
}