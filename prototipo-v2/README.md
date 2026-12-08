# ECOMEL · protótipo v2 (web + Android)

App navegável da carteira ECOMEL com um motor financeiro simulado no navegador. Ele reproduz as regras da `ecomel-api` (commit d4a4123) e uma versão corrigida (**motor v2**), e permite alternar entre as duas para comparar.

> Os dados são fictícios e ficam só no aparelho. O app ainda não chama a API.

## Telas

Painel, Carteira, Cotação, Depositar, Sacar, Transferir, Mercado de FAVOS, Histórico e Administração (com a saúde do sistema: cobertura da liquidez, FAVOS emitidos e bloqueios).

## O que o motor v2 corrige em relação à API atual

1. `MatchingEngineService.executarTroca` passa a debitar os FAVOS do vendedor e o ECM do comprador (hoje só desbloqueia).
2. A parte não executada da ordem continua bloqueada até executar ou ser cancelada (hoje `liberarSaldoRestante` devolve e credita de novo).
3. Ordens da própria carteira são puladas no casamento, em vez de derrubar a transação com self-trade.
4. Os 4,01% de dividendos entram em `liquidezTotal`, e o ECM a receber entra no divisor do índice: cobertura de 100%.
5. A taxa operacional de 0,99% vai para um caixa registrado.
6. Sem o "1 ECM fantasma" de `obterTotalEcm()` no primeiro depósito; o crédito manual de FAVOS paga os dividendos pendentes antes.

Também em `simulador-execucao.html`: o simulador passo a passo da lógica atual, com a trilha de cada método.

## Rodar

- **Navegador:** abra `web/index.html`. Servido por HTTPS, vira PWA instalável (manifesto, ícones e service worker prontos).
- **APK Android (GitHub Actions):** todo push que mexe em `prototipo-v2/` roda o workflow *APK Android (protótipo v2)* e publica o `app-debug.apk` em *Actions › execução › Artifacts*. Também dá para disparar manualmente em *Run workflow*.
- **APK local:** precisa de Node 22, JDK 21 e Android SDK.

```bash
cd prototipo-v2
npm ci
npm run android:apk   # gera android/app/build/outputs/apk/debug/app-debug.apk
```

Para abrir no Android Studio: `npx cap open android`.

## Estrutura

```
prototipo-v2/
├── web/                  # app (index.html, manifest, ícones, service worker)
├── android/              # projeto nativo gerado pelo Capacitor 7
├── capacitor.config.json # appId br.com.ecomel.app
├── simulador-execucao.html
└── package.json
```

## Próximos passos

Portar as correções para os services Java com testes, trocar o motor simulado por chamadas à API e gerar um APK assinado para a Play Store.
