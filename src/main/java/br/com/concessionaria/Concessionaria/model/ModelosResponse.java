package br.com.concessionaria.Concessionaria.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelosResponse {

    private List<Veiculo> modelos;

    public List<Veiculo> getModelos() {
        return modelos;
    }

    public void setModelos(List<Veiculo> modelos) {
        this.modelos = modelos;
    }
}
