package br.edu.ifpb.padroes.estruturais.relatorios;

public class ProxyGeradorRelatorio implements GeradorRelatorio {

    private GeradorRelatorio gerador;
    private Usuario usuario;

    public ProxyGeradorRelatorio(GeradorRelatorio gerador, Usuario usuario) {
        this.gerador = gerador;
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {

        if (!usuario.isAutenticado()) {
            System.out.println("[ERRO] Usuário não autenticado.");
            return null;
        }

        if (!usuario.getPapel().equals("ADMIN")
                && !usuario.getPapel().equals("OPERADOR")) {

            System.out.println("[ERRO] Usuário sem permissão.");
            return null;
        }

        return gerador.gerar(dadosBrutos);
    }
}