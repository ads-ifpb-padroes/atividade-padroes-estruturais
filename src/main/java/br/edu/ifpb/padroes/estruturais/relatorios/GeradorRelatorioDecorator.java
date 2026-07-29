package br.edu.ifpb.padroes.estruturais.relatorios;

public abstract class GeradorRelatorioDecorator implements GeradorRelatorio {

    protected final GeradorRelatorio geradorDecorado;

    public GeradorRelatorioDecorator(GeradorRelatorio geradorDecorado) {
        this.geradorDecorado = geradorDecorado;
    }

    @Override
    public String gerar(String dadosBrutos) {
        return geradorDecorado.gerar(dadosBrutos);
    }
}
