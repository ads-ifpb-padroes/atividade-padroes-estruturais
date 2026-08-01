package br.edu.ifpb.padroes.estruturais.relatorios;

/** Proxy de protecao: decide se a requisicao pode chegar ao gerador real. */
public class GeradorRelatorioComAcesso implements GeradorRelatorio {
    private final GeradorRelatorio geradorReal;
    private final Usuario usuario;

    public GeradorRelatorioComAcesso(GeradorRelatorio geradorReal, Usuario usuario) {
        this.geradorReal = geradorReal;
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (!usuario.isAutenticado()) {
            System.out.println("[ERRO] Usuario nao autenticado tentou gerar relatorio.");
            return null;
        }
        if (!"ADMIN".equals(usuario.getPapel()) && !"OPERADOR".equals(usuario.getPapel())) {
            System.out.println("[ERRO] Usuario sem permissao para gerar relatorios: " + usuario.getNome());
            return null;
        }
        return geradorReal.gerar(dadosBrutos);
    }
}
