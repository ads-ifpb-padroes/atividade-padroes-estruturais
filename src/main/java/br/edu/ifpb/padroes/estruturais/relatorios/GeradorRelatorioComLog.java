package br.edu.ifpb.padroes.estruturais.relatorios;

/**
 * Decorator que acrescenta log sem alterar o gerador concreto.
 */
public class GeradorRelatorioComLog extends GeradorRelatorioDecorator {

    private final Usuario usuario;
    private final String tipo;

    public GeradorRelatorioComLog(GeradorRelatorio geradorDecorado,
                                  Usuario usuario,
                                  String tipo) {
        super(geradorDecorado);
        this.usuario = usuario;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        System.out.println("[LOG] Usuario " + usuario.getNome()
                + " solicitou relatorio tipo " + tipo);

        String resultado = geradorDecorado.gerar(dadosBrutos);

        System.out.println("[LOG] Relatorio gerado com sucesso para "
                + usuario.getNome());
        return resultado;
    }
}
