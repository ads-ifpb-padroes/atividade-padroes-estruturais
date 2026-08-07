package br.edu.ifpb.padroes.estruturais.relatorios;

public abstract class GeradorRelatorioDecorator implements GeradorRelatorio {

    protected final GeradorRelatorio gerador;

    protected GeradorRelatorioDecorator(GeradorRelatorio gerador) {
        this.gerador = gerador;
    }

    @Override
    public String gerar(String dadosBrutos) {
        return gerador.gerar(dadosBrutos);
    }
}
