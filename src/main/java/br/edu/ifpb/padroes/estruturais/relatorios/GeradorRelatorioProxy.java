package br.edu.ifpb.padroes.estruturais.relatorios;

/** Proxy de proteção que controla o acesso ao gerador real. */
public class GeradorRelatorioProxy implements GeradorRelatorio {

    private final GeradorRelatorio geradorReal;
    private final Usuario usuario;

    public GeradorRelatorioProxy(GeradorRelatorio geradorReal, Usuario usuario) {
        this.geradorReal = geradorReal;
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (!usuario.isAutenticado()) {
            System.out.println("[ERRO] Usuario nao autenticado tentou gerar relatorio.");
            return null;
        }

        if (!"ADMIN".equals(usuario.getPapel())
                && !"OPERADOR".equals(usuario.getPapel())) {
            System.out.println("[ERRO] Usuario sem permissao para gerar relatorios: "
                    + usuario.getNome());
            return null;
        }

        return geradorReal.gerar(dadosBrutos);
    }
}
