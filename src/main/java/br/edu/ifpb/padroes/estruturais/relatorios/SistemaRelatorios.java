package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

public class SistemaRelatorios {

    private final Map<String, String> cache = new HashMap<>();
    private final GeradorRelatorio geradorPDF = new GeradorRelatorioPDF();
    private final GeradorRelatorio geradorExcel = new GeradorRelatorioExcel();

    public String gerarRelatorio(Usuario usuario, String dadosBrutos, String tipo) {
        GeradorRelatorio base = switch (tipo) {
            case "PDF" -> geradorPDF;
            case "EXCEL" -> geradorExcel;
            default -> throw new IllegalArgumentException("Tipo de relatorio desconhecido: " + tipo);
        };

        GeradorRelatorio comCacheELog = new CacheDecorator(cache, usuario.getNome(), tipo,
                new LogDecorator(usuario.getNome(), tipo, base));

        return new ControleAcessoProxy(usuario, comCacheELog).gerar(dadosBrutos);
    }

    public Map<String, String> getCache() {
        return cache;
    }

    public GeradorRelatorio getGeradorPDF() {
        return geradorPDF;
    }

    public GeradorRelatorio getGeradorExcel() {
        return geradorExcel;
    }
}
