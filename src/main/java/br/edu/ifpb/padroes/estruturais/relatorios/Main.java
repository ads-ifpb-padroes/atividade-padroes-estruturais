package br.edu.ifpb.padroes.estruturais.relatorios;

public class Main {
    public static void main(String[] args) {
        Usuario admin = new Usuario("Ana", true, "ADMIN");
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");
        Usuario naoLogado = new Usuario("Carla", false, "OPERADOR");

        System.out.println("--- Cenario 1: admin, com cache e log ---");
        GeradorRelatorio cenario1 = new GeradorRelatorioProxy(
                new GeradorCacheDecorator(
                        new GeradorLogDecorator(
                                new GeradorRelatorioPDF(), admin, "PDF"
                        ), admin, "PDF"
                ), admin
        );
        System.out.println(cenario1.gerar("vendas-julho"));

        System.out.println("\n--- Cenario 2: mesma consulta (deve vir do cache) ---");

        GeradorRelatorio cenario2 = new GeradorRelatorioProxy(
                new GeradorCacheDecorator(
                        new GeradorLogDecorator(
                                new GeradorRelatorioPDF(), admin, "PDF"
                        ), admin, "PDF"
                ), admin
        );
        System.out.println(cenario2.gerar("vendas-julho"));

        System.out.println("\n--- Cenario 3: admin, sem cache, com log, outro tipo ---");

        GeradorRelatorio cenario3 = new GeradorRelatorioProxy(
                new GeradorLogDecorator(
                        new GeradorRelatorioExcel(), admin, "EXCEL"
                ), admin
        );
        System.out.println(cenario3.gerar("vendas-agosto"));

        System.out.println("\n--- Cenario 4: visitante (sem permissao) ---");

        GeradorRelatorio cenario4 = new GeradorRelatorioProxy(
                new GeradorCacheDecorator(
                        new GeradorRelatorioPDF(), visitante, "PDF"
                ), visitante
        );
        System.out.println(cenario4.gerar("vendas-julho"));

        System.out.println("\n--- Cenario 5: usuario nao autenticado ---");
        GeradorRelatorio cenario5 = new GeradorRelatorioProxy(
                new GeradorCacheDecorator(
                        new GeradorLogDecorator(
                                new GeradorRelatorioPDF(), naoLogado, "PDF"
                        ), naoLogado, "PDF"
                ), naoLogado
        );
        System.out.println(cenario5.gerar("vendas-julho"));
    }
}