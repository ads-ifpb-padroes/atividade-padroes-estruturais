package br.edu.ifpb.padroes.estruturais.relatorios;

public class PermissaoGeradorRelatorioProxy implements GeradorRelatorio {

    private final GeradorRelatorio geradorReal;
    private final Usuario usuario;

    public PermissaoGeradorRelatorioProxy(GeradorRelatorio geradorReal, Usuario usuario) {
        this.geradorReal = geradorReal;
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
        return geradorReal.gerar(dadosBrutos);
    }
}
