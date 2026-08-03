package br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores;

public class GeradorRelatorioExcel implements GeradorRelatorio {
    @Override
    public String gerar(String dadosBrutos) {
        return "[XLSX] Relatorio gerado a partir de: " + dadosBrutos;
    }
}
