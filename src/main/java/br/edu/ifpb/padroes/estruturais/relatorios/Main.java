package br.edu.ifpb.padroes.estruturais.relatorios;

public class Main {

    public static void main(String[] args) {

        SistemaRelatorios sistema = new SistemaRelatorios();

        Usuario admin = new Usuario("Ana", true, "ADMIN");
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");
        Usuario naoLogado = new Usuario("Carla", false, "OPERADOR");

        System.out.println("---- CENARIO 1 ----");

        GeradorRelatorio gerador1 = sistema.criarGerador("PDF", admin);
        gerador1 = new CacheDecorator(gerador1);
        gerador1 = new LogDecorator(gerador1, admin);

        System.out.println(gerador1.gerar("vendas-julho"));

        System.out.println("\n---- CENARIO 2 (CACHE) ----");

        GeradorRelatorio gerador2 = sistema.criarGerador("PDF", admin);
        gerador2 = new CacheDecorator(gerador2);
        gerador2 = new LogDecorator(gerador2, admin);

        System.out.println(gerador2.gerar("vendas-julho"));

        System.out.println("\n---- CENARIO 3 ----");

        GeradorRelatorio gerador3 = sistema.criarGerador("EXCEL", admin);
        gerador3 = new LogDecorator(gerador3, admin);

        System.out.println(gerador3.gerar("vendas-agosto"));

        System.out.println("\n---- CENARIO 4 ----");

        GeradorRelatorio gerador4 = sistema.criarGerador("PDF", visitante);
        gerador4 = new CacheDecorator(gerador4);

        System.out.println(gerador4.gerar("vendas"));

        System.out.println("\n---- CENARIO 5 ----");

        GeradorRelatorio gerador5 = sistema.criarGerador("PDF", naoLogado);
        gerador5 = new CacheDecorator(gerador5);
        gerador5 = new LogDecorator(gerador5, naoLogado);

        System.out.println(gerador5.gerar("vendas"));

    }

}