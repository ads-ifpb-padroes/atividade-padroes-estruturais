package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

/** Decorator que armazena os resultados produzidos pelo gerador decorado. */
public class GeradorRelatorioComCache extends GeradorRelatorioDecorator {

    private final Map<String, String> cache = new HashMap<>();
    private final Usuario usuario;

    public GeradorRelatorioComCache(
            GeradorRelatorio geradorDecorado, Usuario usuario) {
        super(geradorDecorado);
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (cache.containsKey(dadosBrutos)) {
            System.out.println("[LOG] Retornando resultado do cache para "
                    + usuario.getNome());
            return cache.get(dadosBrutos);
        }

        String resultado = geradorDecorado.gerar(dadosBrutos);
        cache.put(dadosBrutos, resultado);
        return resultado;
    }
}
