package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.Map;

/**
 * Decorator que acrescenta cache e pode ser combinado livremente com outros
 * decorators.
 */
public class GeradorRelatorioComCache extends GeradorRelatorioDecorator {

    private final String tipo;
    private final Map<String, String> cache;

    public GeradorRelatorioComCache(GeradorRelatorio geradorDecorado,
                                    String tipo,
                                    Map<String, String> cache) {
        super(geradorDecorado);
        this.tipo = tipo;
        this.cache = cache;
    }

    @Override
    public String gerar(String dadosBrutos) {
        String chave = tipo + ":" + dadosBrutos;

        if (cache.containsKey(chave)) {
            System.out.println("[CACHE] Acerto para " + chave);
            return cache.get(chave);
        }

        System.out.println("[CACHE] Erro para " + chave);
        String resultado = geradorDecorado.gerar(dadosBrutos);
        cache.put(chave, resultado);
        return resultado;
    }
}
