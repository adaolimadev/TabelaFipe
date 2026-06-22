package br.com.alura.TabelaFipe.service;

import java.util.List;

public interface IConvertDados {

    //Cabeçalho genérico para receber uma classe e converter para esta classe conforme o json recebido
    <T> T obterDados(String json, Class<T> classe);

    <T> List<T> obterLista(String json, Class<T> classe);


}
