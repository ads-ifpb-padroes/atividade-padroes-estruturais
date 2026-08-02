package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

public class SistemaRelatorios {

    private final GeradorRelatorio geradorPDF = new GeradorRelatorioPDF();
    private final GeradorRelatorio geradorExcel = new GeradorRelatorioExcel();

    private final Map<String, String> cache = new HashMap<>();

    public String gerarRelatorio(Usuario usuario, String dadosBrutos, String tipo,
                                  boolean usarCache, boolean gerarLog) {

        GeradorRelatorio gerador = dados -> resolverGerador(tipo).gerar(dados);

        if (gerarLog) {
            gerador = new LogGeradorRelatorioDecorator(gerador, usuario.getNome(), tipo);
        }

        if (usarCache) {
            gerador = new CacheGeradorRelatorioDecorator(gerador, cache, tipo);
        }

        GeradorRelatorio protegido = new GeradorRelatorioAcessoProxy(gerador, usuario);

        return protegido.gerar(dadosBrutos);
    }

    private GeradorRelatorio resolverGerador(String tipo) {
        if (tipo.equals("PDF")) {
            return geradorPDF;
        } else if (tipo.equals("EXCEL")) {
            return geradorExcel;
        }
        throw new IllegalArgumentException("Tipo de relatorio desconhecido: " + tipo);
    }
}
