package br.edu.ifpb.padroes.estruturais.relatorios;

public class SistemaRelatorios {

    public GeradorRelatorio criarGerador(String tipo, Usuario usuario) {

        GeradorRelatorio gerador;

        if (tipo.equals("PDF")) {
            gerador = new GeradorRelatorioPDF();
        } else if (tipo.equals("EXCEL")) {
            gerador = new GeradorRelatorioExcel();
        } else {
            throw new IllegalArgumentException("Tipo desconhecido.");
        }

        // Protege o acesso ao relatorio
        return new ProxyGeradorRelatorio(gerador, usuario);
    }

}