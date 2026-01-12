package br.com.concessionaria.Concessionaria.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe) throws Exception;

}

