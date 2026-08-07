package br.edu.ifpb.padroes.estruturais.relatorios;

public class GeradorLogDecorator extends GeradorRelatorioDecorator {
    private Usuario usuario;
    private String tipo;

    public GeradorLogDecorator(GeradorRelatorio envolto, Usuario usuario, String tipo) {
        super(envolto);
        this.usuario = usuario;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        System.out.println("[LOG] Usuario " + usuario.getNome() + " solicitou relatorio tipo " + tipo);
        String resultado = super.gerar(dadosBrutos);
        System.out.println("[LOG] Relatorio gerado com sucesso para " + usuario.getNome());
        return resultado;
    }
}