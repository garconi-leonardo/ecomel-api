package br.com.ecomel.util;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class CalculoFinanceiroUtilsTest {

    @Test
    void deveTruncarParaEscalaDoEcmSemArredondarParaCima() {
        BigDecimal valor = new BigDecimal("1.1234567890123456789");

        BigDecimal resultado = CalculoFinanceiroUtils.formatarEcm(valor);

        assertThat(resultado.scale()).isEqualTo(CalculoFinanceiroUtils.ESCALA_ECM);
        assertThat(resultado).isEqualByComparingTo("1.123456789012345678");
    }

    @Test
    void deveDividirTruncandoOResultado() {
        BigDecimal resultado = CalculoFinanceiroUtils.dividirEcm(BigDecimal.ONE, new BigDecimal("3"));

        assertThat(resultado).isEqualByComparingTo("0.333333333333333333");
    }
}
