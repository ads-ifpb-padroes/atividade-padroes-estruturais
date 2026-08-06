package br.edu.ifpb.padroes.estruturais.relatorios;

public class ControleAcessoGeradorRelatorioProxy implements GeradorRelatorio {

    private final GeradorRelatorio delegado;
    private final Usuario usuario;

    public ControleAcessoGeradorRelatorioProxy(GeradorRelatorio delegado, Usuario usuario) {
        this.delegado = delegado;
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (!usuario.isAutenticado()) {
            System.out.println("[ERRO] Usuario nao autenticado tentou gerar relatorio.");
            return null;
        }
        if (!usuario.getPapel().equals("ADMIN") && !usuario.getPapel().equals("OPERADOR")) {
            System.out.println("[ERRO] Usuario sem permissao para gerar relatorios: " + usuario.getNome());
            return null;
        }
        return delegado.gerar(dadosBrutos);
    }
}
