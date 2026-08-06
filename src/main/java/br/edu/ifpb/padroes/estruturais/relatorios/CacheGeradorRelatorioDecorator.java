package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.Map;

public class CacheGeradorRelatorioDecorator implements GeradorRelatorio {

    private final GeradorRelatorio delegado;
    private final Map<String, String> cache;
    private final String chaveCache;
    private final Usuario usuario;
    private final boolean registrarCacheHit;

    public CacheGeradorRelatorioDecorator(GeradorRelatorio delegado, Map<String, String> cache,
                                          String chaveCache, Usuario usuario, boolean registrarCacheHit) {
        this.delegado = delegado;
        this.cache = cache;
        this.chaveCache = chaveCache;
        this.usuario = usuario;
        this.registrarCacheHit = registrarCacheHit;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (cache.containsKey(chaveCache)) {
            if (registrarCacheHit) {
                System.out.println("[LOG] Retornando resultado do cache para " + usuario.getNome());
            }
            return cache.get(chaveCache);
        }

        String resultado = delegado.gerar(dadosBrutos);
        cache.put(chaveCache, resultado);
        return resultado;
    }
}
