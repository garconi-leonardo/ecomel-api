package br.com.ecomel.util;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class CalculoFinanceiroUtils {

    public static final int ESCALA_ECM = 18;
    public static final int ESCALA_FAVOS = 8;

    // Arredonda sempre para baixo para o sistema nunca creditar mais do que o devido.
    public static BigDecimal formatarEcm(BigDecimal valor) {
        return valor.setScale(ESCALA_ECM, RoundingMode.DOWN);
    }

    public static BigDecimal dividirEcm(BigDecimal dividendo, BigDecimal divisor) {
        return dividendo.divide(divisor, ESCALA_ECM, RoundingMode.DOWN);
    }
}
