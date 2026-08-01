package br.edu.ifpb.padroes.estruturais.relatorios;

/** Decorator que registra a solicitacao e a conclusao da geracao. */
public class GeradorRelatorioComLog implements GeradorRelatorio {
    private final GeradorRelatorio geradorDecorado;
    private final Usuario usuario;
    private final String tipo;

    public GeradorRelatorioComLog(GeradorRelatorio geradorDecorado, Usuario usuario, String tipo) {
        this.geradorDecorado = geradorDecorado;
        this.usuario = usuario;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        System.out.println("[LOG] Usuario " + usuario.getNome() + " solicitou relatorio tipo " + tipo);
        String resultado = geradorDecorado.gerar(dadosBrutos);
        if (resultado != null) {
            System.out.println("[LOG] Relatorio gerado com sucesso para " + usuario.getNome());
        }
        return resultado;
    }
}
