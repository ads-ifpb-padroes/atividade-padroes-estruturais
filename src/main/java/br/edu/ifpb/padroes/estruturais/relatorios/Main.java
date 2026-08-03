package br.edu.ifpb.padroes.estruturais.relatorios;

import br.edu.ifpb.padroes.estruturais.relatorios.internal.Cache;
import br.edu.ifpb.padroes.estruturais.relatorios.internal.LogDecorator;
import br.edu.ifpb.padroes.estruturais.relatorios.internal.ProxySeguranca;
import br.edu.ifpb.padroes.estruturais.relatorios.internal.Usuario;
import br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores.GeradorRelatorio;
import br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores.GeradorRelatorioExcel;
import br.edu.ifpb.padroes.estruturais.relatorios.internal.geradores.GeradorRelatorioPDF;

public class Main {
    public static void main(String[] args) {
        Usuario admin = new Usuario("Ana", true, "ADMIN");
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");
        Usuario naoLogado = new Usuario("Carla", false, "OPERADOR");

        System.out.println("--- Cenario 1: admin, com cache e log ---");

        GeradorRelatorio basePdf = new GeradorRelatorioPDF();
        GeradorRelatorio logPdf = new LogDecorator(basePdf, admin, "PDF");
        GeradorRelatorio cachePdf = new Cache(logPdf, "PDF", admin);
        GeradorRelatorio geradorCenario1 = new ProxySeguranca(cachePdf, admin);
        System.out.println(geradorCenario1.gerar("vendas-julho"));

        System.out.println("\n--- Cenario 2: mesma consulta (deve vir do cache) ---");
        System.out.println(geradorCenario1.gerar("vendas-julho"));

        System.out.println("\n--- Cenario 3: admin, sem cache, com log, outro tipo ---");

        GeradorRelatorio baseExcel = new GeradorRelatorioExcel();
        GeradorRelatorio logExcel = new LogDecorator(baseExcel, admin, "EXCEL");
        GeradorRelatorio geradorCenario3 = new ProxySeguranca(logExcel, admin);
        System.out.println(geradorCenario3.gerar("vendas-agosto"));

        System.out.println("\n--- Cenario 4: visitante (sem permissao) ---");
        GeradorRelatorio geradorCenario4 = new ProxySeguranca(cachePdf, visitante);
        System.out.println(geradorCenario4.gerar("vendas-julho"));

        System.out.println("\n--- Cenario 5: usuario nao autenticado ---");
        GeradorRelatorio geradorCenario5 = new ProxySeguranca(cachePdf, naoLogado);
        System.out.println(geradorCenario5.gerar("vendas-julho"));
    }
}