package br.edu.ifpb.padroes.estruturais.relatorios;

public class ControleAcessoProxy implements GeradorRelatorio {

    private final Usuario usuario;
    private final GeradorRelatorio alvo;

    public ControleAcessoProxy(Usuario usuario, GeradorRelatorio alvo) {
        this.usuario = usuario;
        this.alvo = alvo;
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
        return alvo.gerar(dadosBrutos);
    }
}
