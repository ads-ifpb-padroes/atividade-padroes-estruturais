package br.edu.ifpb.padroes.estruturais.relatorios.internal;

import br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores.GeradorRelatorio;

public class ProxySeguranca implements GeradorRelatorio {
    private GeradorRelatorio delegate;
    private Usuario usuario;

    public ProxySeguranca(GeradorRelatorio delegate, Usuario usuario) {
        this.delegate = delegate;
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
        
        
        return delegate.gerar(dadosBrutos);
    }
}
