package br.edu.ifpb.padroes.estruturais.relatorios;

public class GeradorRelatorioProxy implements GeradorRelatorio {

    private GeradorRelatorio geradorReal;
    private Usuario usuario;

    public GeradorRelatorioProxy(
            GeradorRelatorio geradorReal,
            Usuario usuario) {

        this.geradorReal = geradorReal;
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {

        if (!usuario.isAutenticado()) {
            System.out.println(
                    "[ERRO] Usuario nao autenticado tentou gerar relatorio."
            );

            return null;
        }

        boolean temPermissao =
                "ADMIN".equals(usuario.getPapel())
                || "OPERADOR".equals(usuario.getPapel());

        if (!temPermissao) {
            System.out.println(
                    "[ERRO] Usuario sem permissao para gerar relatorios: "
                    + usuario.getNome()
            );

            return null;
        }

        return geradorReal.gerar(dadosBrutos);
    }
}