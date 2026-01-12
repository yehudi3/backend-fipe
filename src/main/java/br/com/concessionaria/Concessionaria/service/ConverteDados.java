package br.com.concessionaria.Concessionaria.service;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ConverteDados implements IConverteDados {
    private ObjectMapper mapper = new ObjectMapper();
    
    @Override
    public <T> T obterDados(String json, Class<T> classe) throws Exception {
        try {
            return mapper.readValue(json, classe);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao converter json" , e );
        }
        

    }
}

