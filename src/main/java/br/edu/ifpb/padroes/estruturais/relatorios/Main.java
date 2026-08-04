package br.edu.ifpb.padroes.estruturais.relatorios;

public class Main {
    public static void main(String[] args) {
        Usuario admin = new Usuario("Ana", true, "ADMIN");
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");
        Usuario naoLogado = new Usuario("Carla", false, "OPERADOR");

        SistemaRelatorios sistema = new SistemaRelatorios();

        System.out.println("--- Cenario 1: admin, com cache e log ---");
        System.out.println(sistema.gerarRelatorio(admin, "vendas-julho", "PDF"));

        System.out.println("--- Cenario 2: mesma consulta (deve vir do cache) ---");
        System.out.println(sistema.gerarRelatorio(admin, "vendas-julho", "PDF"));

        System.out.println("--- Cenario 3: admin, sem cache, com log, outro tipo ---");
        GeradorRelatorio excelSomenteLog = new LogDecorator(admin.getNome(), "EXCEL", sistema.getGeradorExcel());
        System.out.println(new ControleAcessoProxy(admin, excelSomenteLog).gerar("vendas-agosto"));

        System.out.println("--- Cenario 4: visitante (sem permissao) ---");
        GeradorRelatorio pdfSomenteCache = new CacheDecorator(sistema.getCache(), visitante.getNome(),
                "PDF", sistema.getGeradorPDF());
        System.out.println(new ControleAcessoProxy(visitante, pdfSomenteCache).gerar("vendas-julho"));

        System.out.println("--- Cenario 5: usuario nao autenticado ---");
        System.out.println(sistema.gerarRelatorio(naoLogado, "vendas-julho", "PDF"));
    }
}
