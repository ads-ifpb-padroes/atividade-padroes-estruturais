package br.edu.ifpb.padroes.estruturais.relatorios;

public class LogGeradorRelatorioDecorator implements GeradorRelatorio {

    private final GeradorRelatorio delegado;
    private final Usuario usuario;
    private final String tipo;

    public LogGeradorRelatorioDecorator(GeradorRelatorio delegado, Usuario usuario, String tipo) {
        this.delegado = delegado;
        this.usuario = usuario;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        System.out.println("[LOG] Usuario " + usuario.getNome() + " solicitou relatorio tipo " + tipo);
        String resultado = delegado.gerar(dadosBrutos);
        System.out.println("[LOG] Relatorio gerado com sucesso para " + usuario.getNome());
        return resultado;
    }
}
