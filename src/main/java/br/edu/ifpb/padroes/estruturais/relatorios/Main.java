package br.edu.ifpb.padroes.estruturais.relatorios;

public class Main {
    public static void main(String[] args) {
        Usuario admin = new Usuario("Ana", true, "ADMIN");
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");
        Usuario naoLogado = new Usuario("Carla", false, "OPERADOR");

        GeradorRelatorio pdfComLog = new GeradorRelatorioComLog(
                new GeradorRelatorioPDF(), admin, "PDF");
        GeradorRelatorio pdfComCacheELog = new GeradorRelatorioComCache(
                pdfComLog, admin);
        SistemaRelatorios sistemaPdfAdmin = new SistemaRelatorios(
                new GeradorRelatorioProxy(pdfComCacheELog, admin));

        GeradorRelatorio excelComLog = new GeradorRelatorioComLog(
                new GeradorRelatorioExcel(), admin, "EXCEL");
        SistemaRelatorios sistemaExcelAdmin = new SistemaRelatorios(
                new GeradorRelatorioProxy(excelComLog, admin));

        SistemaRelatorios sistemaPdfVisitante = new SistemaRelatorios(
                new GeradorRelatorioProxy(new GeradorRelatorioPDF(), visitante));
        SistemaRelatorios sistemaPdfNaoLogado = new SistemaRelatorios(
                new GeradorRelatorioProxy(new GeradorRelatorioPDF(), naoLogado));

        System.out.println("--- Cenario 1: admin, com cache e log ---");
        System.out.println(sistemaPdfAdmin.gerarRelatorio("vendas-julho"));

        System.out.println("--- Cenario 2: mesma consulta (deve vir do cache) ---");
        System.out.println(sistemaPdfAdmin.gerarRelatorio("vendas-julho"));

        System.out.println("--- Cenario 3: admin, sem cache, com log, outro tipo ---");
        System.out.println(sistemaExcelAdmin.gerarRelatorio("vendas-agosto"));

        System.out.println("--- Cenario 4: visitante (sem permissao) ---");
        System.out.println(sistemaPdfVisitante.gerarRelatorio("vendas-julho"));

        System.out.println("--- Cenario 5: usuario nao autenticado ---");
        System.out.println(sistemaPdfNaoLogado.gerarRelatorio("vendas-julho"));
    }
}
