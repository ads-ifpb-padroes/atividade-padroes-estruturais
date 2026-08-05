package br.edu.ifpb.padroes.estruturais.relatorios.factory;

import br.edu.ifpb.padroes.estruturais.relatorios.core.GeradorRelatorio;
import br.edu.ifpb.padroes.estruturais.relatorios.core.GeradorRelatorioPDF;
import br.edu.ifpb.padroes.estruturais.relatorios.core.GeradorRelatorioExcel;

public class GeradorRelatorioFactory {
    
    public static GeradorRelatorio criarGerador(String tipo) {
        if (tipo.equals("PDF")) {
            return new GeradorRelatorioPDF();
        } else if (tipo.equals("EXCEL")) {
            return new GeradorRelatorioExcel();
        } else {
            throw new IllegalArgumentException("Tipo de relatorio desconhecido: " + tipo);
        }
    }
}