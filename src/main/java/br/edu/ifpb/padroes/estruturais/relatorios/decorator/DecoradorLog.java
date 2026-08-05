package br.edu.ifpb.padroes.estruturais.relatorios.decorator;

import br.edu.ifpb.padroes.estruturais.relatorios.core.GeradorRelatorio;

public class DecoradorLog extends DecoradorRelatorio {
    private String tipoRelatorio;
    private String usuarioNome;

    public DecoradorLog(GeradorRelatorio wrapped, String tipoRelatorio, String usuarioNome) {
        super(wrapped);
        this.tipoRelatorio = tipoRelatorio;
        this.usuarioNome = usuarioNome;
    }

    @Override
    public String gerar(String dadosBrutos) {
        System.out.println("[LOG] Usuario " + usuarioNome + " solicitou relatorio tipo " + tipoRelatorio);
        String resultado = super.gerar(dadosBrutos);
        System.out.println("[LOG] Relatorio gerado com sucesso para " + usuarioNome);
        return resultado;
    }
}