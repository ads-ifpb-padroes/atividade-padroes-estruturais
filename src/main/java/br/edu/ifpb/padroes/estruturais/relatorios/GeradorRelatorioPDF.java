package br.edu.ifpb.padroes.estruturais.relatorios;

public class GeradorRelatorioPDF implements GeradorRelatorio {
    @Override
    public String gerar(String dadosBrutos) {
      
        return "[PDF] Relatorio gerado a partir de: " + dadosBrutos;
    }
}
