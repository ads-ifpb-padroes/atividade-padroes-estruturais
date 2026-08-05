package br.edu.ifpb.padroes.estruturais.relatorios.decorator;

import br.edu.ifpb.padroes.estruturais.relatorios.GeradorRelatorio;
import br.edu.ifpb.padroes.estruturais.relatorios.Usuario;

public class LogDecorator extends GeradorRelatorioDecorator {

    private final Usuario usuario;
    private final String tipo;

    public LogDecorator(GeradorRelatorio gerador,
                        Usuario usuario,
                        String tipo) {
        super(gerador);
        this.usuario = usuario;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {

        System.out.println("[LOG] Usuario " + usuario.getNome()
                + " solicitou relatorio tipo " + tipo);

        String resultado = gerador.gerar(dadosBrutos);

        System.out.println("[LOG] Relatorio gerado com sucesso para "
                + usuario.getNome());

        return resultado;
    }
}