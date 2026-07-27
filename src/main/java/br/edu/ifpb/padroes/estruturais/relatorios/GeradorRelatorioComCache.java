package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

public class GeradorRelatorioComCache
        extends GeradorRelatorioDecorator {

    private Map<String, String> cache = new HashMap<>();
    private Usuario usuario;

    public GeradorRelatorioComCache(
            GeradorRelatorio geradorDecorado,
            Usuario usuario) {

        super(geradorDecorado);
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {

        if (cache.containsKey(dadosBrutos)) {

            System.out.println(
                    "[LOG] Retornando resultado do cache para "
                    + usuario.getNome()
            );

            return cache.get(dadosBrutos);
        }

        String resultado = geradorDecorado.gerar(dadosBrutos);

        if (resultado != null) {
            cache.put(dadosBrutos, resultado);
        }

        return resultado;
    }
}