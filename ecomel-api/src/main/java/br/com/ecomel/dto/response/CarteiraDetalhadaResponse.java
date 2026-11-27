package br.com.ecomel.dto.response;

import java.util.List;

/**
 * Resumo de saldos da carteira com as ordens abertas ou parciais do usuário.
 */
public record CarteiraDetalhadaResponse(
    CarteiraResponse resumo,
    List<OrdemFavoResponse> minhasOrdens
) {
}
