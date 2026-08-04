package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.Map;

public class CacheDecorator implements GeradorRelatorio {

    private final Map<String, String> cache;
    private final String nomeUsuario;
    private final String tipo;
    private final GeradorRelatorio proximo;

    public CacheDecorator(Map<String, String> cache, String nomeUsuario, String tipo, GeradorRelatorio proximo) {
        this.cache = cache;
        this.nomeUsuario = nomeUsuario;
        this.tipo = tipo;
        this.proximo = proximo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        String chaveCache = tipo + ":" + dadosBrutos;
        if (cache.containsKey(chaveCache)) {
            System.out.println("[LOG] Retornando resultado do cache para " + nomeUsuario);
            return cache.get(chaveCache);
        }
        String resultado = proximo.gerar(dadosBrutos);
        cache.put(chaveCache, resultado);
        return resultado;
    }
}
