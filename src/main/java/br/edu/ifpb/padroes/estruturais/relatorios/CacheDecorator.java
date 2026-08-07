package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.Map;

public class CacheDecorator extends GeradorRelatorioDecorator {

    private final Map<String, String> cache;
    private final String usuarioNome;
    private final String chaveCache;

    public CacheDecorator(GeradorRelatorio gerador, Map<String, String> cache, String usuarioNome, String chaveCache) {
        super(gerador);
        this.cache = cache;
        this.usuarioNome = usuarioNome;
        this.chaveCache = chaveCache;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (cache.containsKey(chaveCache)) {
            System.out.println("[LOG] Retornando resultado do cache para " + usuarioNome);
            return cache.get(chaveCache);
        }

        String resultado = super.gerar(dadosBrutos);
        if (resultado != null) {
            cache.put(chaveCache, resultado);
        }
        return resultado;
    }
}
