package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

public class SistemaRelatorios {

    private final GeradorRelatorio geradorPDF = new GeradorRelatorioPDF();
    private final GeradorRelatorio geradorExcel = new GeradorRelatorioExcel();
    private final Map<String, String> cache = new HashMap<>();

    public String gerarRelatorio(Usuario usuario, String dadosBrutos, String tipo,
                                  boolean usarCache, boolean gerarLog) {

        String chaveCache = tipo + ":" + dadosBrutos;
        GeradorRelatorio gerador = selecionarGerador(tipo);

        if (usarCache) {
            gerador = new CacheDecorator(gerador, cache, usuario.getNome(), chaveCache);
        }
        if (gerarLog) {
            gerador = new LogDecorator(gerador, cache, usuario.getNome(), tipo, chaveCache);
        }
        gerador = new ProxyAutorizacao(gerador, usuario);

        return gerador.gerar(dadosBrutos);
    }

    private GeradorRelatorio selecionarGerador(String tipo) {
        return switch (tipo) {
            case "PDF" -> geradorPDF;
            case "EXCEL" -> geradorExcel;
            default -> throw new IllegalArgumentException("Tipo de relatorio desconhecido: " + tipo);
        };
    }
}
