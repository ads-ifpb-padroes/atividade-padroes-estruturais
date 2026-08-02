package br.edu.ifpb.padroes.estruturais.relatorios;

public abstract class GeradorRelatorioDecorator implements GeradorRelatorio {

    protected final GeradorRelatorio delegado;

    protected GeradorRelatorioDecorator(GeradorRelatorio delegado) {
        this.delegado = delegado;
    }

    @Override
    public String gerar(String dadosBrutos) {
        return delegado.gerar(dadosBrutos);
    }
}
