package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.Map;

public class CacheGeradorRelatorioDecorator extends GeradorRelatorioDecorator {

    private final Map<String, String> cache;
    private final String tipo;

    public CacheGeradorRelatorioDecorator(GeradorRelatorio delegado, Map<String, String> cache, String tipo) {
        super(delegado);
        this.cache = cache;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        String chave = tipo + ":" + dadosBrutos;

        if (cache.containsKey(chave)) {
            return cache.get(chave);
        }

        String resultado = super.gerar(dadosBrutos);
        cache.put(chave, resultado);
        return resultado;
    }
}
