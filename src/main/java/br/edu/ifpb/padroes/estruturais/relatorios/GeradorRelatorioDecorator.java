package br.edu.ifpb.padroes.estruturais.relatorios;

public abstract class GeradorRelatorioDecorator implements GeradorRelatorio {

    protected GeradorRelatorio wrappee;

    public GeradorRelatorioDecorator(GeradorRelatorio wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public String gerar(String dadosBrutos) {
        return wrappee.gerar(dadosBrutos);
    }
}
