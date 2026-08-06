package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

public class SistemaRelatorios {

    private final GeradorRelatorio geradorPDF = new GeradorRelatorioPDF();
    private final GeradorRelatorio geradorExcel = new GeradorRelatorioExcel();

    private final Map<String, String> cache = new HashMap<>();

    public String gerarRelatorio(Usuario usuario, String dadosBrutos, String tipo,
                                  boolean usarCache, boolean gerarLog) {
        GeradorRelatorio gerador = montarGerador(usuario, dadosBrutos, tipo, usarCache, gerarLog);
        return gerador.gerar(dadosBrutos);
    }

    private GeradorRelatorio montarGerador(Usuario usuario, String dadosBrutos, String tipo,
                                           boolean usarCache, boolean gerarLog) {
        GeradorRelatorio gerador = obterGeradorBase(tipo);

        if (gerarLog) {
            gerador = new LogGeradorRelatorioDecorator(gerador, usuario, tipo);
        }
        if (usarCache) {
            String chaveCache = tipo + ":" + dadosBrutos;
            gerador = new CacheGeradorRelatorioDecorator(gerador, cache, chaveCache, usuario, gerarLog);
        }

        return new ControleAcessoGeradorRelatorioProxy(gerador, usuario);
    }

    private GeradorRelatorio obterGeradorBase(String tipo) {
        if (tipo.equals("PDF")) {
            return geradorPDF;
        } else if (tipo.equals("EXCEL")) {
            return geradorExcel;
        }
        throw new IllegalArgumentException("Tipo de relatorio desconhecido: " + tipo);
    }
}
