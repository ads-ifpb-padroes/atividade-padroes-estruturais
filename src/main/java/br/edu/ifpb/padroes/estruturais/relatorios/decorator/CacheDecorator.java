package br.edu.ifpb.padroes.estruturais.relatorios.decorator;

import br.edu.ifpb.padroes.estruturais.relatorios.GeradorRelatorio;

import java.util.Map;

public class CacheDecorator extends GeradorRelatorioDecorator {

    private final Map<String, String> cache;
    private final String tipo;

    public CacheDecorator(GeradorRelatorio gerador,
                          Map<String, String> cache,
                          String tipo) {
        super(gerador);
        this.cache = cache;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {

        String chave = tipo + ":" + dadosBrutos;

        // Verifica se o relatório já foi gerado anteriormente
        if (cache.containsKey(chave)) {
            return cache.get(chave);
        }

        // Caso não exista no cache, delega a geração para o próximo objeto da cadeia
        String resultado = gerador.gerar(dadosBrutos);

        // Armazena o resultado para futuras consultas
        cache.put(chave, resultado);

        return resultado;
    }
}