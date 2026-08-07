package br.edu.ifpb.padroes.estruturais.relatorios;

public class GeradorRelatorioProxy implements GeradorRelatorio {
    private GeradorRelatorio geradorEnvolto;
    private Usuario usuario;

    public GeradorRelatorioProxy(GeradorRelatorio geradorEnvolto, Usuario usuario) {
        this.geradorEnvolto = geradorEnvolto;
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
        return geradorEnvolto.gerar(dadosBrutos);
    }
}