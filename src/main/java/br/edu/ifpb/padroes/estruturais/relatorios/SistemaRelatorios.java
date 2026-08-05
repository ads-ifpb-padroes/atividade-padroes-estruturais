package br.edu.ifpb.padroes.estruturais.relatorios;

import br.edu.ifpb.padroes.estruturais.relatorios.core.GeradorRelatorio;
import br.edu.ifpb.padroes.estruturais.relatorios.proxy.ProxySeguranca;
import br.edu.ifpb.padroes.estruturais.relatorios.proxy.Usuario;
import br.edu.ifpb.padroes.estruturais.relatorios.decorator.DecoradorCache;
import br.edu.ifpb.padroes.estruturais.relatorios.decorator.DecoradorLog;
import br.edu.ifpb.padroes.estruturais.relatorios.factory.GeradorRelatorioFactory;

public class SistemaRelatorios {

    public String gerarRelatorio(Usuario usuario, String dadosBrutos, String tipo,
                                  boolean usarCache, boolean gerarLog) {
        
        // 1. Cria o gerador base baseado no tipo
        GeradorRelatorio geradorBase = GeradorRelatorioFactory.criarGerador(tipo);
        
        // 2. Aplica decorators conforme necessidade
        GeradorRelatorio geradorDecorado = geradorBase;
        
        if (usarCache) {
            geradorDecorado = new DecoradorCache(geradorDecorado, usuario.getNome());
        }
        
        if (gerarLog) {
            geradorDecorado = new DecoradorLog(geradorDecorado, tipo, usuario.getNome());
        }
        
        // 3. Aplica proxy de segurança (sempre presente)
        GeradorRelatorio geradorSeguro = new ProxySeguranca(geradorDecorado, usuario);
        
        // 4. Gera o relatório
        return geradorSeguro.gerar(dadosBrutos);
    }
}