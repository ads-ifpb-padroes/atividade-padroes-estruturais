package br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores;

public abstract class GeradorRelatorioDecorado implements GeradorRelatorio {
    protected GeradorRelatorio delegate;

    public GeradorRelatorioDecorado(GeradorRelatorio delegate) {
        this.delegate = delegate;
    }

    @Override
    public String gerar(String dadosBrutos) {
        return delegate.gerar(dadosBrutos);
    }
}