package br.edu.ifpb.padroes.estruturais.relatorios;

/**
 * Componente-base dos decorators de GeradorRelatorio.
 */
public abstract class GeradorRelatorioDecorator implements GeradorRelatorio {

    protected final GeradorRelatorio geradorDecorado;

    protected GeradorRelatorioDecorator(GeradorRelatorio geradorDecorado) {
        this.geradorDecorado = geradorDecorado;
    }
}
