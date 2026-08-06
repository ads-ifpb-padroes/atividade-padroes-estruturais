package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

public class CacheDecorator extends GeradorRelatorioDecorator {

    private static final Map<String, String> cache = new HashMap<>();

    public CacheDecorator(GeradorRelatorio gerador) {
        super(gerador);
    }

    @Override
    public String gerar(String dadosBrutos) {

        if (cache.containsKey(dadosBrutos)) {
            System.out.println("[CACHE] Resultado recuperado do cache.");
            return cache.get(dadosBrutos);
        }

        String resultado = super.gerar(dadosBrutos);

        cache.put(dadosBrutos, resultado);

        return resultado;
    }
}