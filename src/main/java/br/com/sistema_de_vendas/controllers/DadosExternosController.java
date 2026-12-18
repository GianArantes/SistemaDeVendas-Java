package br.com.sistema_de_vendas.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema_de_vendas.dtos.CnpjResponseDTO;
import br.com.sistema_de_vendas.services.ConsultaCnpjService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/dados-externos")
@RequiredArgsConstructor
/**
 * Classe DadosExternosController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class DadosExternosController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ConsultaCnpjService consultaCnpjService;

    @GetMapping("/cnpj/{cnpj}")
    /**
     * Executa a responsabilidade de buscarPorCnpj.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<CnpjResponseDTO> buscarPorCnpj(@PathVariable String cnpj) {

        String cnpjLimpo = cnpj == null ? "" : cnpj.replaceAll("\\D", "");
        if (cnpjLimpo.length() != 14) {
            throw new IllegalArgumentException("CNPJ deve conter exatamente 14 dígitos");
        }
        CnpjResponseDTO dados = consultaCnpjService.consultar(cnpjLimpo);
        return ResponseEntity.ok(dados);
    }

}

