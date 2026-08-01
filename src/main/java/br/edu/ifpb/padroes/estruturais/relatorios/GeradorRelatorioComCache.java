package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.Map;

/** Decorator que reutiliza resultados ja gerados. */
public class GeradorRelatorioComCache implements GeradorRelatorio {
    private final GeradorRelatorio geradorDecorado;
    private final Map<String, String> cache;
    private final String tipo;

    public GeradorRelatorioComCache(GeradorRelatorio geradorDecorado, Map<String, String> cache, String tipo) {
        this.geradorDecorado = geradorDecorado;
        this.cache = cache;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        String chave = tipo + ":" + dadosBrutos;
        if (cache.containsKey(chave)) {
            System.out.println("[CACHE] Retornando resultado armazenado para " + tipo + ".");
            return cache.get(chave);
        }
        String resultado = geradorDecorado.gerar(dadosBrutos);
        if (resultado != null) {
            cache.put(chave, resultado);
        }
        return resultado;
    }
}
