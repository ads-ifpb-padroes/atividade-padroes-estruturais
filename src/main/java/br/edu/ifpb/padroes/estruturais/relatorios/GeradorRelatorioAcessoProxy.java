package br.edu.ifpb.padroes.estruturais.relatorios;

public class GeradorRelatorioAcessoProxy implements GeradorRelatorio {

    private final GeradorRelatorio geradorReal;
    private final Usuario usuario;

    public GeradorRelatorioAcessoProxy(GeradorRelatorio geradorReal, Usuario usuario) {
        this.geradorReal = geradorReal;
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (!usuario.isAutenticado()) {
            System.out.println("[ERRO] Usuario nao autenticado tentou gerar relatorio.");
            return null;
        }

        if (!temPermissao(usuario)) {
            System.out.println("[ERRO] Usuario sem permissao para gerar relatorios: " + usuario.getNome());
            return null;
        }

        return geradorReal.gerar(dadosBrutos);
    }

    private boolean temPermissao(Usuario usuario) {
        return usuario.getPapel().equals("ADMIN") || usuario.getPapel().equals("OPERADOR");
    }
}
