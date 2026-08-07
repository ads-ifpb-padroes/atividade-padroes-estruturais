package br.edu.ifpb.padroes.estruturais.relatorios;

public class Main {
    public static void main(String[] args) {
        SistemaRelatorios sistema = new SistemaRelatorios();

        Usuario admin = new Usuario("Ana", true, "ADMIN");
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");
        Usuario naoLogado = new Usuario("Carla", false, "OPERADOR");

        System.out.println("--- Cenario 1: admin, com cache e log ---");
        GeradorRelatorio geradorComCacheELog = sistema.comControleAcesso(
                sistema.comCache(
                        sistema.comLog(sistema.criarGeradorPDF(), admin, "PDF"),
                        "PDF", admin),
                admin);
        System.out.println(sistema.gerarRelatorio("vendas-julho", geradorComCacheELog));

        System.out.println("--- Cenario 2: mesma consulta (deve vir do cache) ---");
        System.out.println(sistema.gerarRelatorio("vendas-julho", geradorComCacheELog));

        System.out.println("--- Cenario 3: admin, sem cache, com log, outro tipo ---");
        GeradorRelatorio geradorComLog = sistema.comControleAcesso(
                sistema.comLog(sistema.criarGeradorExcel(), admin, "EXCEL"),
                admin);
        System.out.println(sistema.gerarRelatorio("vendas-agosto", geradorComLog));

        System.out.println("--- Cenario 4: visitante (sem permissao) ---");
        GeradorRelatorio geradorVisitante = sistema.comControleAcesso(
                sistema.comCache(sistema.criarGeradorPDF(), "PDF", null),
                visitante);
        System.out.println(sistema.gerarRelatorio("vendas-julho", geradorVisitante));

        System.out.println("--- Cenario 5: usuario nao autenticado ---");
        GeradorRelatorio geradorNaoLogado = sistema.comControleAcesso(
                sistema.comCache(
                        sistema.comLog(sistema.criarGeradorPDF(), naoLogado, "PDF"),
                        "PDF", naoLogado),
                naoLogado);
        System.out.println(sistema.gerarRelatorio("vendas-julho", geradorNaoLogado));
    }
}
