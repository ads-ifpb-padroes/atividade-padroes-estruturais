package br.edu.ifpb.padroes.estruturais.relatorios.internal;

import br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores.GeradorRelatorio;
import br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores.GeradorRelatorioDecorado;

public class LogDecorator extends GeradorRelatorioDecorado {
    private Usuario usuario;
    private String tipo;

    public LogDecorator(GeradorRelatorio delegate, Usuario usuario, String tipo) {
        super(delegate);
        this.usuario = usuario;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        System.out.println("[LOG] Usuario " + usuario.getNome() + " solicitou relatorio tipo " + tipo);
        
        String resultado = super.gerar(dadosBrutos);
        
        if (resultado != null) {
            System.out.println("[LOG] Relatorio gerado com sucesso para " + usuario.getNome());
        }
        return resultado;
    }
}