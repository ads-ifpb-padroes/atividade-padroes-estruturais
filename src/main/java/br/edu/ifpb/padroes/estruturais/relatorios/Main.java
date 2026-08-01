package br.edu.ifpb.padroes.estruturais.relatorios;

public class Main {
    public static void main(String[] args) {
        SistemaRelatorios sistema = new SistemaRelatorios();
        Usuario admin = new Usuario("Ana", true, "ADMIN");
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");
        Usuario naoLogado = new Usuario("Carla", false, "OPERADOR");

        System.out.println("--- Cenario 1: admin, com cache e log ---");
        GeradorRelatorio comCacheELog = sistema.proteger(
                sistema.comLog(sistema.comCache(sistema.criarGerador("PDF"), "PDF"), admin, "PDF"), admin);
        System.out.println(comCacheELog.gerar("vendas-julho"));

        System.out.println("--- Cenario 2: mesma consulta (deve vir do cache) ---");
        System.out.println(comCacheELog.gerar("vendas-julho"));

        System.out.println("--- Cenario 3: admin, sem cache, com log, outro tipo ---");
        GeradorRelatorio comLog = sistema.proteger(
                sistema.comLog(sistema.criarGerador("EXCEL"), admin, "EXCEL"), admin);
        System.out.println(comLog.gerar("vendas-agosto"));

        System.out.println("--- Cenario 4: visitante (sem permissao) ---");
        GeradorRelatorio visitanteComCache = sistema.proteger(
                sistema.comCache(sistema.criarGerador("PDF"), "PDF"), visitante);
        System.out.println(visitanteComCache.gerar("vendas-julho"));

        System.out.println("--- Cenario 5: usuario nao autenticado ---");
        GeradorRelatorio naoLogadoComCacheELog = sistema.proteger(
                sistema.comLog(sistema.comCache(sistema.criarGerador("PDF"), "PDF"), naoLogado, "PDF"), naoLogado);
        System.out.println(naoLogadoComCacheELog.gerar("vendas-julho"));
    }
}
