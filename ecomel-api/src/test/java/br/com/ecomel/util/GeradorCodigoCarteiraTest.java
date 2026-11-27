package br.com.ecomel.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class GeradorCodigoCarteiraTest {

    private final GeradorCodigoCarteira gerador = new GeradorCodigoCarteira();

    @Test
    void deveIniciarEmAAA000QuandoNaoHaCodigoAnterior() {
        assertThat(gerador.incrementar(null)).isEqualTo("AAA000");
        assertThat(gerador.incrementar("  ")).isEqualTo("AAA000");
    }

    @ParameterizedTest
    @CsvSource({
            "AAA000, AAA001",
            "AAA009, AAA010",
            "AAA999, AAB000",
            "AAZ999, ABA000",
            "AZZ999, BAA000"
    })
    void deveIncrementarOCodigo(String atual, String esperado) {
        assertThat(gerador.incrementar(atual)).isEqualTo(esperado);
    }

    @Test
    void deveExpandirOCodigoQuandoASequenciaEsgota() {
        assertThat(gerador.incrementar("ZZZ999")).isEqualTo("AAAA0000");
    }
}
