package br.edu.ifpb.padroes.estruturais.relatorios;

/** Cliente que solicita a geração sem conhecer autorização, cache ou log. */
public class SistemaRelatorios {

    private final GeradorRelatorio gerador;

    public SistemaRelatorios(GeradorRelatorio gerador) {
        this.gerador = gerador;
    }

    public String gerarRelatorio(String dadosBrutos) {
        return gerador.gerar(dadosBrutos);
    }
}
