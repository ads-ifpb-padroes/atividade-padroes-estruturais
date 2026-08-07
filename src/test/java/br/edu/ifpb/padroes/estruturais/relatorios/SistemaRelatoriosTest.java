package br.edu.ifpb.padroes.estruturais.relatorios;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class SistemaRelatoriosTest {

    @Test
    void deveBloquearUsuarioSemPermissao() {
        SistemaRelatorios sistema = new SistemaRelatorios();
        Usuario visitante = new Usuario("Bruno", true, "VISITANTE");

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));
        try {
            String resultado = sistema.gerarRelatorio(visitante, "vendas-julho", "PDF", true, false);
            assertNull(resultado);
            assertTrue(output.toString().contains("sem permissao"));
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void deveUsarCacheQuandoHouverConsultaRepetida() {
        SistemaRelatorios sistema = new SistemaRelatorios();
        Usuario admin = new Usuario("Ana", true, "ADMIN");

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));
        try {
            String primeira = sistema.gerarRelatorio(admin, "vendas-julho", "PDF", true, true);
            String segunda = sistema.gerarRelatorio(admin, "vendas-julho", "PDF", true, true);
            assertEquals(primeira, segunda);
            assertTrue(output.toString().contains("Retornando resultado do cache"));
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void devePermitirCombinarCacheELogSemNovasClasses() {
        SistemaRelatorios sistema = new SistemaRelatorios();
        Usuario admin = new Usuario("Ana", true, "ADMIN");

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));
        try {
            sistema.gerarRelatorio(admin, "vendas-agosto", "EXCEL", true, true);
            assertTrue(output.toString().contains("[LOG]"));
        } finally {
            System.setOut(originalOut);
        }
    }
}
