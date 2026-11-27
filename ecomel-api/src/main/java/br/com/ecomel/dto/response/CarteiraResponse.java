package br.com.ecomel.dto.response;

import java.math.BigDecimal;

/**
 * Saldos de uma carteira.
 *
 * @param codigoCarteira        código público da carteira (ex.: AAA000)
 * @param tokenEcomel           total de ECM, incluindo o valor bloqueado em ordens
 * @param saldoEcomelDisponivel ECM livre para uso
 * @param saldoRealECM          valor do saldo em ECM multiplicado pelo índice atual
 * @param saldoFavos            total de FAVOS, incluindo o valor bloqueado em ordens
 * @param saldoFavosDisponivel  FAVOS livres para negociação
 * @param favosEmOrdem          FAVOS bloqueados em ordens de venda abertas
 * @param ecmEmOrdem            ECM bloqueado em ordens de compra abertas
 * @param indiceAtual           índice global usado no cálculo
 */
public record CarteiraResponse(
        String codigoCarteira,
        BigDecimal tokenEcomel,
        BigDecimal saldoEcomelDisponivel,
        BigDecimal saldoRealECM,
        BigDecimal saldoFavos,
        BigDecimal saldoFavosDisponivel,
        BigDecimal favosEmOrdem,
        BigDecimal ecmEmOrdem,
        BigDecimal indiceAtual
) {
}
