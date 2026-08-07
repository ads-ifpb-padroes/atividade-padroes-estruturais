package br.edu.ifpb.padroes.estruturais.relatorios;

import java.util.Map;

public class LogDecorator extends GeradorRelatorioDecorator {

    private final Map<String, String> cache;
    private final String usuarioNome;
    private final String tipo;
    private final String chaveCache;

    public LogDecorator(GeradorRelatorio gerador, Map<String, String> cache, String usuarioNome, String tipo,
                        String chaveCache) {
        super(gerador);
        this.cache = cache;
        this.usuarioNome = usuarioNome;
        this.tipo = tipo;
        this.chaveCache = chaveCache;
    }

    @Override
    public String gerar(String dadosBrutos) {
        if (cache.containsKey(chaveCache)) {
            return super.gerar(dadosBrutos);
        }

        System.out.println("[LOG] Usuario " + usuarioNome + " solicitou relatorio tipo " + tipo);
        String resultado = super.gerar(dadosBrutos);
        if (resultado == null) {
            return null;
        }
        System.out.println("[LOG] Relatorio gerado com sucesso para " + usuarioNome);
        return resultado;
    }
}
