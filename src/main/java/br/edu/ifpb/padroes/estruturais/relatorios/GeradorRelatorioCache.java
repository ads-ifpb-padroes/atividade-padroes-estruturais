package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.Map;

public class GeradorRelatorioCache extends GeradorRelatorioDecorator {

    private final Map<String, String> cache;
    private final String tipo;
    private final Usuario usuarioParaLog;

    public GeradorRelatorioCache(GeradorRelatorio wrappee, Map<String, String> cache,
                                 String tipo, Usuario usuarioParaLog) {
        super(wrappee);
        this.cache = cache;
        this.tipo = tipo;
        this.usuarioParaLog = usuarioParaLog;
    }

    @Override
    public String gerar(String dadosBrutos) {
        String chaveCache = tipo + ":" + dadosBrutos;

        if (cache.containsKey(chaveCache)) {
            if (usuarioParaLog != null) {
                System.out.println("[LOG] Retornando resultado do cache para " + usuarioParaLog.getNome());
            }
            return cache.get(chaveCache);
        }

        String resultado = wrappee.gerar(dadosBrutos);
        cache.put(chaveCache, resultado);
        return resultado;
    }
}
