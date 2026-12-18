package br.com.sistema_de_vendas.models.Enum;

import java.text.Normalizer;
import java.util.Locale;

/**
 * Classe TipoPrazo do pacote br.com.sistema_de_vendas.models.Enum.
 * Responsável pelas responsabilidades de enum relacionadas ao fluxo da aplicação.
 */
public enum TipoPrazo {
    A_VISTA,
    A_PRAZO;

    /**
     * Executa a responsabilidade de fromString.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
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

