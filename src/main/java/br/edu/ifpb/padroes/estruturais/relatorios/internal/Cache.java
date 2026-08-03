package br.edu.ifpb.padroes.estruturais.relatorios.internal;

import java.util.HashMap;
import java.util.Map;

import br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores.GeradorRelatorio;
import br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores.GeradorRelatorioDecorado;

public class Cache extends GeradorRelatorioDecorado {
    
    private static Map<String, String> cache = new HashMap<>();
    
    private String tipo;
    private Usuario usuario;

    public Cache(GeradorRelatorio delegate, String tipo, Usuario usuario) {
        super(delegate);
        this.tipo = tipo;
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {
        String chaveCache = tipo + ":" + dadosBrutos;
        
        if (cache.containsKey(chaveCache)) {
            System.out.println("[LOG] Retornando resultado do cache para " + usuario.getNome());
            return cache.get(chaveCache);
        }

        String resultado = super.gerar(dadosBrutos);
        
        if (resultado != null) {
            cache.put(chaveCache, resultado);
        }
        return resultado;
    }
}