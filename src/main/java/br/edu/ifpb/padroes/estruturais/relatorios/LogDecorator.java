package br.edu.ifpb.padroes.estruturais.relatorios;

public class LogDecorator extends GeradorRelatorioDecorator {

    private Usuario usuario;

    public LogDecorator(GeradorRelatorio gerador, Usuario usuario) {
        super(gerador);
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {

        System.out.println("[LOG] " + usuario.getNome() + " iniciou geração.");

        String resultado = super.gerar(dadosBrutos);

        System.out.println("[LOG] Relatório gerado com sucesso.");

        return resultado;
    }
}