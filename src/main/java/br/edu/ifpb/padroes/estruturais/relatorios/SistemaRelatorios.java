package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

public class SistemaRelatorios {
    private final Map<String, String> cache = new HashMap<>();

    /** Retorna apenas o gerador do formato solicitado, sem comportamentos extras. */
    public GeradorRelatorio criarGerador(String tipo) {
        return switch (tipo) {
            case "PDF" -> new GeradorRelatorioPDF();
            case "EXCEL" -> new GeradorRelatorioExcel();
            default -> throw new IllegalArgumentException("Tipo de relatorio desconhecido: " + tipo);
        };
    }

    public GeradorRelatorio comCache(GeradorRelatorio gerador, String tipo) {
        return new GeradorRelatorioComCache(gerador, cache, tipo);
    }

    public GeradorRelatorio comLog(GeradorRelatorio gerador, Usuario usuario, String tipo) {
        return new GeradorRelatorioComLog(gerador, usuario, tipo);
    }

    /** A protecao fica sempre na camada mais externa do fluxo. */
    public GeradorRelatorio proteger(GeradorRelatorio gerador, Usuario usuario) {
        return new GeradorRelatorioComAcesso(gerador, usuario);
    }
}
