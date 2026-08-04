package br.edu.ifpb.padroes.estruturais.relatorios;

public class LogDecorator implements GeradorRelatorio {

    private final String nomeUsuario;
    private final String tipo;
    private final GeradorRelatorio proximo;

    public LogDecorator(String nomeUsuario, String tipo, GeradorRelatorio proximo) {
        this.nomeUsuario = nomeUsuario;
        this.tipo = tipo;
        this.proximo = proximo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        System.out.println("[LOG] Usuario " + nomeUsuario + " solicitou relatorio tipo " + tipo);
        String resultado = proximo.gerar(dadosBrutos);
        System.out.println("[LOG] Relatorio gerado com sucesso para " + nomeUsuario);
        return resultado;
    }
}
