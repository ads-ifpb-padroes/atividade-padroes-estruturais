package br.edu.ifpb.padroes.estruturais.relatorios;

/**
 * Proxy de proteção: controla o acesso ao gerador real.
 */
public class GeradorRelatorioProtegido implements GeradorRelatorio {

    private final GeradorRelatorio geradorReal;
    private final Usuario usuario;

    public GeradorRelatorioProtegido(GeradorRelatorio geradorReal,
                                     Usuario usuario) {
        this.geradorReal = geradorReal;
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (!usuario.isAutenticado()) {
            System.out.println("[ERRO] Usuario nao autenticado tentou gerar relatorio.");
            return null;
        }

        boolean autorizado = "ADMIN".equals(usuario.getPapel())
                || "OPERADOR".equals(usuario.getPapel());

        if (!autorizado) {
            System.out.println("[ERRO] Usuario sem permissao para gerar relatorios: "
                    + usuario.getNome());
            return null;
        }

        return geradorReal.gerar(dadosBrutos);
    }
}
