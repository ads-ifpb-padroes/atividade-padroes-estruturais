package br.edu.ifpb.padroes.estruturais.relatorios;

public class Main {
    public static void main(String[] args) {
        SistemaRelatorios sistema = new SistemaRelatorios();

        Usuario admin = new Usuario("Ana", true, "ADMIN");
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");
        Usuario naoLogado = new Usuario("Carla", false, "OPERADOR");

        // Decorators podem ser combinados livremente. O Proxy fica por fora
        // para impedir que cache/log sejam executados quando não houver acesso.
        GeradorRelatorio pdfComCacheELog = sistema.proteger(
                sistema.adicionarCache(
                        sistema.adicionarLog(
                                sistema.obterGerador("PDF"), admin, "PDF"),
                        "PDF"),
                admin);

        System.out.println("--- Cenario 1: admin, com cache e log ---");
        System.out.println(pdfComCacheELog.gerar("vendas-julho"));

        System.out.println("--- Cenario 2: mesma consulta (deve vir do cache) ---");
        System.out.println(pdfComCacheELog.gerar("vendas-julho"));

        GeradorRelatorio excelComLog = sistema.proteger(
                sistema.adicionarLog(
                        sistema.obterGerador("EXCEL"), admin, "EXCEL"),
                admin);

        System.out.println("--- Cenario 3: admin, sem cache, com log, outro tipo ---");
        System.out.println(excelComLog.gerar("vendas-agosto"));

        GeradorRelatorio pdfVisitante = sistema.proteger(
                sistema.adicionarCache(sistema.obterGerador("PDF"), "PDF"),
                visitante);

        System.out.println("--- Cenario 4: visitante (sem permissao) ---");
        System.out.println(pdfVisitante.gerar("vendas-julho"));

        GeradorRelatorio pdfNaoLogado = sistema.proteger(
                sistema.adicionarCache(
                        sistema.adicionarLog(
                                sistema.obterGerador("PDF"), naoLogado, "PDF"),
                        "PDF"),
                naoLogado);

        System.out.println("--- Cenario 5: usuario nao autenticado ---");
        System.out.println(pdfNaoLogado.gerar("vendas-julho"));
    }
}
