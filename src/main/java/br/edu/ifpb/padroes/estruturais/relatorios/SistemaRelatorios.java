package br.edu.ifpb.padroes.estruturais.relatorios;

import br.edu.ifpb.padroes.estruturais.relatorios.decorator.CacheDecorator;
import br.edu.ifpb.padroes.estruturais.relatorios.decorator.LogDecorator;
import br.edu.ifpb.padroes.estruturais.relatorios.proxy.ProxyControleAcesso;

import java.util.HashMap;
import java.util.Map;

public class SistemaRelatorios {

    private final GeradorRelatorio geradorPDF = new GeradorRelatorioPDF();
    private final GeradorRelatorio geradorExcel = new GeradorRelatorioExcel();

    private final Map<String, String> cache = new HashMap<>();

    public String gerarRelatorio(Usuario usuario,
                                 String dadosBrutos,
                                 String tipo,
                                 boolean usarCache,
                                 boolean gerarLog) {

        GeradorRelatorio gerador;

        // Escolhe o gerador concreto
        if (tipo.equals("PDF")) {
            gerador = geradorPDF;
        } else if (tipo.equals("EXCEL")) {
            gerador = geradorExcel;
        } else {
            throw new IllegalArgumentException("Tipo de relatorio desconhecido: " + tipo);
        }

        // Adiciona cache, se solicitado
        if (usarCache) {
            gerador = new CacheDecorator(gerador, cache, tipo);
        }

        // Adiciona log, se solicitado
        if (gerarLog) {
            gerador = new LogDecorator(gerador, usuario, tipo);
        }

        // Sempre passa pelo proxy de acesso
        gerador = new ProxyControleAcesso(gerador, usuario);

        return gerador.gerar(dadosBrutos);
    }
}