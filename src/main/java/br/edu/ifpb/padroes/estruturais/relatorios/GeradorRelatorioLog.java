package br.edu.ifpb.padroes.estruturais.relatorios;

public class GeradorRelatorioLog extends GeradorRelatorioDecorator {

    private final Usuario usuario;
    private final String tipo;

    public GeradorRelatorioLog(GeradorRelatorio wrappee, Usuario usuario, String tipo) {
        super(wrappee);
        this.usuario = usuario;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        System.out.println("[LOG] Usuario " + usuario.getNome() + " solicitou relatorio tipo " + tipo);
        String resultado = wrappee.gerar(dadosBrutos);
        System.out.println("[LOG] Relatorio gerado com sucesso para " + usuario.getNome());
        return resultado;
    }
}
