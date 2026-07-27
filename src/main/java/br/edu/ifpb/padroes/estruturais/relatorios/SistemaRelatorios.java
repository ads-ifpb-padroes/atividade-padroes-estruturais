package br.edu.ifpb.padroes.estruturais.relatorios;

public class SistemaRelatorios {

    public String gerarRelatorio(
            GeradorRelatorio gerador,
            String dadosBrutos) {

        return gerador.gerar(dadosBrutos);
    }
}