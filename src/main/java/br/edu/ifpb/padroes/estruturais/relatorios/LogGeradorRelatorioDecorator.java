package br.edu.ifpb.padroes.estruturais.relatorios;

public class LogGeradorRelatorioDecorator extends GeradorRelatorioDecorator {

    private final String nomeUsuario;
    private final String tipo;

    public LogGeradorRelatorioDecorator(GeradorRelatorio delegado, String nomeUsuario, String tipo) {
        super(delegado);
        this.nomeUsuario = nomeUsuario;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        System.out.println("[LOG] Usuario " + nomeUsuario + " solicitou relatorio tipo " + tipo);
        String resultado = super.gerar(dadosBrutos);
        System.out.println("[LOG] Relatorio gerado com sucesso para " + nomeUsuario);
        return resultado;
    }
}
