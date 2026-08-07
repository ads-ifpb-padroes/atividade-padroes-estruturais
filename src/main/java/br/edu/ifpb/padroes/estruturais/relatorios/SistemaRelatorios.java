package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.HashMap;
import java.util.Map;

public class SistemaRelatorios {

    private final Map<String, String> cache = new HashMap<>();

    public GeradorRelatorio criarGeradorPDF() {
        return new GeradorRelatorioPDF();
    }

    public GeradorRelatorio criarGeradorExcel() {
        return new GeradorRelatorioExcel();
    }

    public GeradorRelatorio comLog(GeradorRelatorio gerador, Usuario usuario, String tipo) {
        return new GeradorRelatorioLog(gerador, usuario, tipo);
    }

    public GeradorRelatorio comCache(GeradorRelatorio gerador, String tipo, Usuario usuarioParaLog) {
        return new GeradorRelatorioCache(gerador, cache, tipo, usuarioParaLog);
    }

    public GeradorRelatorio comControleAcesso(GeradorRelatorio gerador, Usuario usuario) {
        return new GeradorRelatorioProxy(gerador, usuario);
    }

    public String gerarRelatorio(String dadosBrutos, GeradorRelatorio gerador) {
        return gerador.gerar(dadosBrutos);
    }
}
