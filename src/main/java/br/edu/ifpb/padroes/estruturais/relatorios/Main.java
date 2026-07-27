package br.edu.ifpb.padroes.estruturais.relatorios;

public class Main {

    public static void main(String[] args) {

        SistemaRelatorios sistema = new SistemaRelatorios();

        Usuario admin = new Usuario(
                "Ana",
                true,
                "ADMIN"
        );

        Usuario visitante = new Usuario(
                "Bruno",
                true,
                "VISITANTE"
        );

        Usuario naoLogado = new Usuario(
                "Carla",
                false,
                "OPERADOR"
        );

        /*
         * CENÁRIOS 1 E 2
         * PDF com log, cache e controle de acesso.
         */

        GeradorRelatorio gerador =
                new GeradorRelatorioPDF();

        gerador =
                new GeradorRelatorioComLog(
                        gerador,
                        admin,
                        "PDF"
                );

        gerador =
                new GeradorRelatorioComCache(
                        gerador,
                        admin
                );

        gerador =
                new GeradorRelatorioProxy(
                        gerador,
                        admin
                );

        System.out.println(
                "--- Cenario 1: admin, com cache e log ---"
        );

        System.out.println(
                sistema.gerarRelatorio(
                        gerador,
                        "vendas-julho"
                )
        );

        System.out.println(
                "--- Cenario 2: mesma consulta (deve vir do cache) ---"
        );

        System.out.println(
                sistema.gerarRelatorio(
                        gerador,
                        "vendas-julho"
                )
        );

        /*
         * CENÁRIO 3
         * Excel com log e controle de acesso, mas sem cache.
         */

        GeradorRelatorio geradorExcel =
                new GeradorRelatorioExcel();

        geradorExcel =
                new GeradorRelatorioComLog(
                        geradorExcel,
                        admin,
                        "EXCEL"
                );

        geradorExcel =
                new GeradorRelatorioProxy(
                        geradorExcel,
                        admin
                );

        System.out.println(
                "--- Cenario 3: admin, sem cache, com log, outro tipo ---"
        );

        System.out.println(
                sistema.gerarRelatorio(
                        geradorExcel,
                        "vendas-agosto"
                )
        );

        /*
         * CENÁRIO 4
         * Visitante autenticado, mas sem permissão.
         */

        GeradorRelatorio geradorVisitante =
                new GeradorRelatorioPDF();

        geradorVisitante =
                new GeradorRelatorioComCache(
                        geradorVisitante,
                        visitante
                );

        geradorVisitante =
                new GeradorRelatorioProxy(
                        geradorVisitante,
                        visitante
                );

        System.out.println(
                "--- Cenario 4: visitante (sem permissao) ---"
        );

        System.out.println(
                sistema.gerarRelatorio(
                        geradorVisitante,
                        "vendas-julho"
                )
        );

        /*
         * CENÁRIO 5
         * Usuária com papel permitido, mas não autenticada.
         */

        GeradorRelatorio geradorNaoLogado =
                new GeradorRelatorioPDF();

        geradorNaoLogado =
                new GeradorRelatorioComLog(
                        geradorNaoLogado,
                        naoLogado,
                        "PDF"
                );

        geradorNaoLogado =
                new GeradorRelatorioComCache(
                        geradorNaoLogado,
                        naoLogado
                );

        geradorNaoLogado =
                new GeradorRelatorioProxy(
                        geradorNaoLogado,
                        naoLogado
                );

        System.out.println(
                "--- Cenario 5: usuario nao autenticado ---"
        );

        System.out.println(
                sistema.gerarRelatorio(
                        geradorNaoLogado,
                        "vendas-julho"
                )
        );
    }
}