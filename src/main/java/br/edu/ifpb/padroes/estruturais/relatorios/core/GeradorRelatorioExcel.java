package br.edu.ifpb.padroes.estruturais.relatorios.core;

public class GeradorRelatorioExcel implements GeradorRelatorio {
    @Override
    public String gerar(String dadosBrutos) {
        // Simula processamento pesado de geração do relatório em Excel
        return "[XLSX] Relatorio gerado a partir de: " + dadosBrutos;
    }
}