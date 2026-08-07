package br.edu.ifpb.padroes.estruturais.relatorios;
import java.util.HashMap;
import java.util.Map;

public class GeradorCacheDecorator extends GeradorRelatorioDecorator {
    // Cache global estático para persistir entre as diferentes invocações
    private static Map<String, String> cacheGlobal = new HashMap<>();
    private Usuario usuario;
    private String tipo;

    public GeradorCacheDecorator(GeradorRelatorio envolto, Usuario usuario, String tipo) {
        super(envolto);
        this.usuario = usuario;
        this.tipo = tipo;
    }

    @Override
    public String gerar(String dadosBrutos) {
        String chave = tipo + ":" + dadosBrutos;

        if (cacheGlobal.containsKey(chave)) {
            System.out.println("[LOG] Retornando resultado do cache para " + usuario.getNome());
            return cacheGlobal.get(chave);
        }

        String resultado = super.gerar(dadosBrutos);

        if (resultado != null) { // Apenas armazena se o relatório foi de fato gerado
            cacheGlobal.put(chave, resultado);
        }

        return resultado;
    }
}