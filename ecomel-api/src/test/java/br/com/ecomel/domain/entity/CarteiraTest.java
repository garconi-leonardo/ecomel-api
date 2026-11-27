package br.com.ecomel.domain.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarteiraTest {

    private Carteira carteira;

    @BeforeEach
    void setUp() {
        carteira = new Carteira();
        carteira.creditarEcomel(new BigDecimal("100"));
    }

    @Test
    void saldoDisponivelDeveDescontarOValorBloqueado() {
        carteira.bloquearEcomel(new BigDecimal("30"));

        assertThat(carteira.getSaldoEcomelDisponivel()).isEqualByComparingTo("70");
        assertThat(carteira.temSaldoEcomelSuficiente(new BigDecimal("71"))).isFalse();
    }

    @Test
    void naoDevePermitirBloquearMaisDoQueODisponivel() {
        assertThatThrownBy(() -> carteira.bloquearEcomel(new BigDecimal("100.01")))
                .isInstanceOf(RuntimeException.class);
    }

    @Test
    void naoDevePermitirDebitarAlemDoSaldo() {
        assertThatThrownBy(() -> carteira.debitarEcomel(new BigDecimal("150")))
                .isInstanceOf(RuntimeException.class);
        assertThat(carteira.getTokenEcomel()).isEqualByComparingTo("100");
    }

    @Test
    void saldoRealDeveSerOSaldoMultiplicadoPeloIndice() {
        assertThat(carteira.getSaldoReal(new BigDecimal("1.5"))).isEqualByComparingTo("150.00");
        assertThat(carteira.getSaldoReal(BigDecimal.ZERO)).isEqualByComparingTo("0");
    }

    @Test
    void deveMovimentarFavos() {
        carteira.creditarFavos(new BigDecimal("10"));
        carteira.bloquearFavos(new BigDecimal("4"));

        assertThat(carteira.getSaldoFavosDisponivel()).isEqualByComparingTo("6");

        carteira.liberarFavos(new BigDecimal("4"));
        carteira.debitarFavos(new BigDecimal("10"));

        assertThat(carteira.getSaldoFavos()).isEqualByComparingTo("0");
    }
}
