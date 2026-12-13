package br.com.sistema_de_vendas.models.Enum;

import java.text.Normalizer;
import java.util.Locale;

public enum TipoPrazo {
    A_VISTA,
    A_PRAZO;

    public static TipoPrazo fromString(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            return null;
        }

        String semAcento = Normalizer.normalize(rawValue.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");

        String normalizado = semAcento
                .toUpperCase(Locale.ROOT)
                .replaceAll("[\\s-]+", "_");

        return TipoPrazo.valueOf(normalizado);
    }

}
