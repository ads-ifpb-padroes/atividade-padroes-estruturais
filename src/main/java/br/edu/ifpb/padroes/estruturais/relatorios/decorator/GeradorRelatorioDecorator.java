package br.edu.ifpb.padroes.estruturais.relatorios.decorator;
import br.edu.ifpb.padroes.estruturais.relatorios.GeradorRelatorio;

public abstract class GeradorRelatorioDecorator
        implements GeradorRelatorio {

    protected GeradorRelatorio gerador;

    public GeradorRelatorioDecorator(GeradorRelatorio gerador) {
        this.gerador = gerador;
    }
}
