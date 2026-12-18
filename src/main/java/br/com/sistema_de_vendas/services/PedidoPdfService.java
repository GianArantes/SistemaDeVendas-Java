/*
- Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
- This program is free software: you can redistribute it and/or modify
- it under the terms of the GNU General Public License as published by
- the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.models.ClienteModel;
import br.com.sistema_de_vendas.models.PedidoItemModel;
import br.com.sistema_de_vendas.models.PedidoModel;
import br.com.sistema_de_vendas.models.PrazoModel;
import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import br.com.sistema_de_vendas.models.TransportadoraModel;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.repositories.PedidoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
/**
 * Classe PedidoPdfService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class PedidoPdfService {

    /**
     * Executa a responsabilidade de of.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static final Locale PT_BR = Locale.of("pt", "BR");
    /**
     * Executa a responsabilidade de ofPattern.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static final DateTimeFormatter DATA_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final PedidoRepository pedidoRepository;

    @Transactional(readOnly = true)
    /**
     * Executa a responsabilidade de gerarPdfPorId.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public byte[] gerarPdfPorId(Long pedidoId) {
        PedidoModel pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new BusinessException("Pedido não encontrado: " + pedidoId));

        String html = montarHtml(pedido);
        return converterHtmlParaPdf(html);
    }

    /**
     * Executa a responsabilidade de montarHtml.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String montarHtml(PedidoModel pedido) {
        StringBuilder linhasItens = new StringBuilder();

        if (pedido.getItens() != null && !pedido.getItens().isEmpty()) {
            for (PedidoItemModel item : pedido.getItens()) {
                BigDecimal precoUnitario = valorOuZero(item.getPrecoUnitario());
                int quantidade = item.getQuantidade() != null ? item.getQuantidade() : 0;
                BigDecimal subtotal = precoUnitario.multiply(BigDecimal.valueOf(quantidade));
                String nomeProduto = (item.getProduto() != null)
                        ? escaparHtml(item.getProduto().getNome())
                        : "Produto não informado";

                linhasItens.append("<tr>")
                        .append("<td>").append(nomeProduto).append("</td>")
                        .append("<td class='num'>").append(quantidade).append("</td>")
                        .append("<td class='num'>").append(formatarMoeda(precoUnitario)).append("</td>")
                        .append("<td class='num'>").append(formatarMoeda(subtotal)).append("</td>")
                        .append("</tr>");
            }
        } else {
            linhasItens.append("<tr><td colspan='4' style='text-align:center;'>Nenhum item registrado.</td></tr>");
        }

        String numeroPedido = pedido.getId() != null ? String.valueOf(pedido.getId()) : "-";
        String dataEmissao = pedido.getDataEmissao() != null ? pedido.getDataEmissao().format(DATA_FMT) : "-";
        String estado = escaparHtml(valorOuTraco(pedido.getEstado()));
        String cliente = formatarCliente(pedido.getCliente());
        String vendedor = formatarVendedor(pedido.getVendedor());
        String tabelaPreco = formatarTabelaPreco(pedido.getTabelaPreco());
        String frete = pedido.getFrete() != null ? escaparHtml(pedido.getFrete().name()) : "-";
        String transportadora = formatarTransportadora(pedido.getTransportadora());
        String prazo = formatarPrazo(pedido.getPrazo());

        String blocoObservacao = (pedido.getObservacao() != null && !pedido.getObservacao().isBlank())
                ? "<div class='obs'><strong>Observações:</strong><br/>"
                        + escaparHtml(pedido.getObservacao()).replace("\n", "<br/>") + "</div>"
                : "";

        return """
                <!DOCTYPE html>
                <html lang="pt-BR">
                <head>
                  <meta charset="UTF-8" />
                  <style>
                    body { font-family: Arial, sans-serif; font-size: 11.5px; color: #222; margin: 24px; }
                    .header { border-bottom: 2px solid #222; padding-bottom: 8px; margin-bottom: 14px; }
                    h1 { font-size: 18px; margin: 0 0 4px 0; }
                    .sub { color: #555; font-size: 11px; }
                    table.info { width: 100%%; border-collapse: collapse; margin-bottom: 14px; }
                    table.info td { border: 1px solid #ddd; padding: 6px 8px; vertical-align: top; }
                    table.itens { width: 100%%; border-collapse: collapse; margin-top: 8px; }
                    table.itens th, table.itens td { border: 1px solid #ccc; padding: 7px 8px; }
                    table.itens th { background-color: #f2f2f2; text-align: left; }
                    .num { text-align: right; }
                    table.totais { width: 42%%; margin-left: auto; border-collapse: collapse; margin-top: 14px; }
                    table.totais td { border: 1px solid #ddd; padding: 6px 8px; }
                    table.totais tr.destaque td { background-color: #f2f2f2; font-weight: bold; font-size: 13px; }
                    .obs { margin-top: 16px; border: 1px solid #ddd; background-color: #fafafa; padding: 8px 10px; }
                  </style>
                </head>
                <body>
                  <div class="header">
                    <h1>Pedido / Orçamento #%s</h1>
                    <div class="sub">Data de Emissão: %s &nbsp;|&nbsp; UF Destino: %s</div>
                  </div>

                  <table class="info">
                    <tr>
                      <td style="width: 55%%;"><strong>Cliente:</strong> %s</td>
                      <td style="width: 45%%;"><strong>Vendedor:</strong> %s</td>
                    </tr>
                    <tr>
                      <td><strong>Tabela de Preço:</strong> %s</td>
                      <td><strong>Prazo de Pagamento:</strong> %s</td>
                    </tr>
                    <tr>
                      <td><strong>Tipo de Frete:</strong> %s</td>
                      <td><strong>Transportadora:</strong> %s</td>
                    </tr>
                  </table>

                  <table class="itens">
                    <thead>
                      <tr>
                        <th>Produto / Item</th>
                        <th class="num">Qtd</th>
                        <th class="num">Unitário</th>
                        <th class="num">Subtotal</th>
                      </tr>
                    </thead>
                    <tbody>
                      %s
                    </tbody>
                  </table>

                  <table class="totais">
                    <tr>
                      <td>Valor Total Produtos:</td>
                      <td class="num">%s</td>
                    </tr>
                    <tr>
                      <td>Desconto:</td>
                      <td class="num">%s</td>
                    </tr>
                    <tr>
                      <td>Impostos:</td>
                      <td class="num">%s</td>
                    </tr>
                    <tr class="destaque">
                      <td>Valor Total:</td>
                      <td class="num">%s</td>
                    </tr>
                  </table>

                  %s
                </body>
                </html>
                """.formatted(
                numeroPedido,
                dataEmissao,
                estado,
                cliente,
                vendedor,
                tabelaPreco,
                prazo,
                frete,
                transportadora,
                linhasItens,
                formatarMoeda(pedido.getValorTotalProdutos()),
                formatarMoeda(pedido.getDesconto()),
                formatarMoeda(pedido.getImpostos()),
                formatarMoeda(pedido.getValorTotal()),
                blocoObservacao
        );
    }

    /**
     * Executa a responsabilidade de formatarCliente.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String formatarCliente(ClienteModel cliente) {
        if (cliente == null) {
            return "Não informado";
        }
        return escaparHtml(valorOuTraco(cliente.getNomeOficial()));
    }

    /**
     * Executa a responsabilidade de formatarVendedor.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String formatarVendedor(UsuarioModel vendedor) {
        if (vendedor == null) {
            return "-";
        }
        String nome = (vendedor.getNomeCompleto() != null && !vendedor.getNomeCompleto().isBlank())
                ? vendedor.getNomeCompleto()
                : vendedor.getApelido();
        return escaparHtml(valorOuTraco(nome));
    }

    /**
     * Executa a responsabilidade de formatarTabelaPreco.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String formatarTabelaPreco(TabelaPrecoModel tabelaPreco) {
        if (tabelaPreco == null) {
            return "-";
        }
        return escaparHtml(valorOuTraco(tabelaPreco.getNomeTabela()));
    }

    /**
     * Executa a responsabilidade de formatarTransportadora.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String formatarTransportadora(TransportadoraModel transportadora) {
        if (transportadora == null) {
            return "-";
        }
        return escaparHtml(valorOuTraco(transportadora.getRazaoSocial()));
    }

    /**
     * Executa a responsabilidade de formatarPrazo.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String formatarPrazo(PrazoModel prazo) {
        if (prazo == null) {
            return "-";
        }
        return escaparHtml(valorOuTraco(prazo.getPrazo()));
    }

    /**
     * Executa a responsabilidade de formatarMoeda.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String formatarMoeda(BigDecimal valor) {
        NumberFormat moeda = NumberFormat.getCurrencyInstance(PT_BR);
        return moeda.format(valorOuZero(valor));
    }

    /**
     * Executa a responsabilidade de valorOuZero.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private BigDecimal valorOuZero(BigDecimal valor) {
        return valor != null ? valor : BigDecimal.ZERO;
    }

    /**
     * Executa a responsabilidade de valorOuTraco.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String valorOuTraco(String valor) {
        return (valor != null && !valor.isBlank()) ? valor : "-";
    }

    /**
     * Executa a responsabilidade de converterHtmlParaPdf.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private byte[] converterHtmlParaPdf(String html) {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(html, null);
            builder.toStream(outputStream);
            builder.run();
            return outputStream.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao gerar PDF a partir do HTML do pedido", e);
        }
    }

    /**
     * Executa a responsabilidade de escaparHtml.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String escaparHtml(String texto) {
        if (texto == null) {
            return "";
        }
        return texto
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}