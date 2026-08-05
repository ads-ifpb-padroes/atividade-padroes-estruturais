package br.edu.ifpb.padroes.estruturais.relatorios.proxy;

import br.edu.ifpb.padroes.estruturais.relatorios.core.GeradorRelatorio;

public class ProxySeguranca implements GeradorRelatorio {
    private GeradorRelatorio geradorReal;
    private Usuario usuario;

    public ProxySeguranca(GeradorRelatorio geradorReal, Usuario usuario) {
        this.geradorReal = geradorReal;
        this.usuario = usuario;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (!usuario.isAutenticado()) {
            System.out.println("[ERRO] Usuario nao autenticado tentou gerar relatorio.");
            return null;
        }
        
        if (!usuario.temPermissaoParaRelatorios()) {
            System.out.println("[ERRO] Usuario sem permissao para gerar relatorios: " + usuario.getNome());
            return null;
        }
        
        return geradorReal.gerar(dadosBrutos);
    }
}