package br.edu.ifpb.padroes.estruturais.relatorios;

public class Main {
    public static void main(String[] args) {
        SistemaRelatorios sistema = new SistemaRelatorios();

        Usuario admin = new Usuario("Ana", true, "ADMIN");
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");
        Usuario naoLogado = new Usuario("Carla", false, "OPERADOR");

        System.out.println("--- Cenario 1: admin, com cache e log ---");
        GeradorRelatorio geradorCenario1e2 = new PermissaoGeradorRelatorioProxy(
            new CacheDecorator(
                new LogDecorator(new GeradorRelatorioPDF(), admin, "PDF"),
                admin,
                () -> System.out.println("[LOG] Retornando resultado do cache para " + admin.getNome())
            ),
            admin
        );
        System.out.println(sistema.gerarRelatorio(geradorCenario1e2, "vendas-julho"));

        System.out.println("--- Cenario 2: mesma consulta (deve vir do cache) ---");
        System.out.println(sistema.gerarRelatorio(geradorCenario1e2, "vendas-julho"));

        System.out.println("--- Cenario 3: admin, sem cache, com log, outro tipo ---");
        GeradorRelatorio geradorCenario3 = new PermissaoGeradorRelatorioProxy(
            new LogDecorator(new GeradorRelatorioExcel(), admin, "EXCEL"),
            admin
        );
        System.out.println(sistema.gerarRelatorio(geradorCenario3, "vendas-agosto"));

        System.out.println("--- Cenario 4: visitante (sem permissao) ---");
        GeradorRelatorio geradorCenario4 = new PermissaoGeradorRelatorioProxy(
            new CacheDecorator(new GeradorRelatorioPDF(), visitante),
            visitante
        );
        System.out.println(sistema.gerarRelatorio(geradorCenario4, "vendas-julho"));

        System.out.println("--- Cenario 5: usuario nao autenticado ---");
        GeradorRelatorio geradorCenario5 = new PermissaoGeradorRelatorioProxy(
            new CacheDecorator(
                new LogDecorator(new GeradorRelatorioPDF(), naoLogado, "PDF"),
                naoLogado,
                () -> System.out.println("[LOG] Retornando resultado do cache para " + naoLogado.getNome())
            ),
            naoLogado
        );
        System.out.println(sistema.gerarRelatorio(geradorCenario5, "vendas-julho"));
    }
}
