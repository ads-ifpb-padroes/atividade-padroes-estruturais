package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

/**
 * Cliente/fachada simples para selecionar geradores e fornecer o cache
 * compartilhado. As responsabilidades de acesso, log e cache ficam nos
 * objetos Proxy e Decorator.
 */
public class SistemaRelatorios {

    private final GeradorRelatorio geradorPDF = new GeradorRelatorioPDF();
    private final GeradorRelatorio geradorExcel = new GeradorRelatorioExcel();
    private final Map<String, String> cache = new HashMap<>();

    public GeradorRelatorio obterGerador(String tipo) {
        return switch (tipo) {
            case "PDF" -> geradorPDF;
            case "EXCEL" -> geradorExcel;
            default -> throw new IllegalArgumentException(
                    "Tipo de relatorio desconhecido: " + tipo);
        };
    }

    public GeradorRelatorio adicionarCache(GeradorRelatorio gerador,
                                           String tipo) {
        return new GeradorRelatorioComCache(gerador, tipo, cache);
    }

    public GeradorRelatorio adicionarLog(GeradorRelatorio gerador,
                                         Usuario usuario,
                                         String tipo) {
        return new GeradorRelatorioComLog(gerador, usuario, tipo);
    }

    public GeradorRelatorio proteger(GeradorRelatorio gerador,
                                     Usuario usuario) {
        return new GeradorRelatorioProtegido(gerador, usuario);
    }
}
