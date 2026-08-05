package br.edu.ifpb.padroes.estruturais.relatorios.decorator;

import java.util.HashMap;
import java.util.Map;
import br.edu.ifpb.padroes.estruturais.relatorios.core.GeradorRelatorio;

public class DecoradorCache extends DecoradorRelatorio {
    private Map<String, String> cache;
    private String usuarioNome;

    public DecoradorCache(GeradorRelatorio wrapped, String usuarioNome) {
        super(wrapped);
        this.cache = new HashMap<>();
        this.usuarioNome = usuarioNome;
    }

    @Override
    public String gerar(String dadosBrutos) {
        String chaveCache = "cache:" + dadosBrutos;
        
        if (cache.containsKey(chaveCache)) {
            System.out.println("[LOG] Retornando resultado do cache para " + usuarioNome);
            return cache.get(chaveCache);
        }
        
        String resultado = super.gerar(dadosBrutos);
        cache.put(chaveCache, resultado);
        return resultado;
    }
}