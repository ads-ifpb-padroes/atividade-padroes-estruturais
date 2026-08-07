package br.edu.ifpb.padroes.estruturais.relatorios;

public abstract class GeradorRelatorioDecorator implements GeradorRelatorio {
    protected GeradorRelatorio envolto;

    public GeradorRelatorioDecorator(GeradorRelatorio envolto) {
        this.envolto = envolto;
    }

    @Override
    public String gerar(String dadosBrutos) {
        return envolto.gerar(dadosBrutos); // Delega para o próximo componente da corrente
    }
}