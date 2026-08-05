package br.edu.ifpb.padroes.estruturais.relatorios.decorator;

import br.edu.ifpb.padroes.estruturais.relatorios.core.GeradorRelatorio;

public abstract class DecoradorRelatorio implements GeradorRelatorio {
    protected GeradorRelatorio wrapped;

    public DecoradorRelatorio(GeradorRelatorio wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String gerar(String dadosBrutos) {
        return wrapped.gerar(dadosBrutos);
    }
}