package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

public class CacheDecorator extends GeradorRelatorioDecorator {

    private final Map<String, String> cache = new HashMap<>();
    private final Usuario usuario;
    private final Runnable logCallback;

    public CacheDecorator(GeradorRelatorio geradorDecorado, Usuario usuario) {
        this(geradorDecorado, usuario, () -> {});
    }

    public CacheDecorator(GeradorRelatorio geradorDecorado, Usuario usuario, Runnable logCallback) {
        super(geradorDecorado);
        this.usuario = usuario;
        this.logCallback = logCallback;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (cache.containsKey(dadosBrutos)) {
            logCallback.run();
            return cache.get(dadosBrutos);
        }
        String resultado = super.gerar(dadosBrutos);
        cache.put(dadosBrutos, resultado);
        return resultado;
    }
}
