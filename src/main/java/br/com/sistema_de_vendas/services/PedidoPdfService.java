package br.com.sistema_de_vendas.services;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.io.ByteArrayOutputStream;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.models.PedidoModel;
import br.com.sistema_de_vendas.repositories.PedidoRepository;
import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class PedidoPdfService {

    private static final Locale PT_BR = Locale.of("pt", "BR");
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(PT_BR);
    private static final DateTimeFormatter DATA_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final PedidoRepository pedidoRepository;



    @Transactional(readOnly = true)
    public byte[] gerarPdfPorId(Long pedidoId) {
        PedidoModel pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new BusinessException("Pedido não encontrado: " + pedidoId));

        String html = montarHtml(pedido);
        return converterHtmlParaPdf(html);
    }

    private String montarHtml(PedidoModel pedido) {
        StringBuilder linhasItens = new StringBuilder();

        // Exemplo adaptável aos campos reais do seu item de orçamento
        pedido.getItens().forEach(item -> {
            BigDecimal subtotal = item.getPrecoUnitario()
                    .multiply(BigDecimal.valueOf(item.getQuantidade()));

            linhasItens.append("<tr>")
                    .append("<td>").append(escaparHtml(item.getProduto().getNome())).append("</td>")
                    .append("<td style='text-align:right;'>").append(item.getQuantidade()).append("</td>")
                    .append("<td style='text-align:right;'>").append(MOEDA.format(item.getPrecoUnitario())).append("</td>")
                    .append("<td style='text-align:right;'>").append(MOEDA.format(subtotal)).append("</td>")
                    .append("</tr>");
        });

        return """
                <!DOCTYPE html>
                <html lang="pt-BR">
                <head>
                  <meta charset="UTF-8" />
                  <style>
                    body { font-family: Arial, sans-serif; font-size: 12px; color: #222; }
                    h1 { font-size: 18px; margin-bottom: 4px; }
                    table { width: 100%%; border-collapse: collapse; margin-top: 16px; }
                    th, td { border: 1px solid #ccc; padding: 8px; }
                    th { background-color: #f4f4f4; text-align: left; }
                    .total { text-align: right; font-weight: bold; margin-top: 12px; font-size: 14px; }
                  </style>
                </head>
                <body>
                  <h1>Orçamento</h1>
                  <p><strong>Data:</strong> %s</p>
                  <p><strong>Cliente:</strong> %s</p>
                  <table>
                    <thead>
                      <tr>
                        <th>Item</th>
                        <th style='text-align:right;'>Qtd</th>
                        <th style='text-align:right;'>Unitário</th>
                        <th style='text-align:right;'>Subtotal</th>
                      </tr>
                    </thead>
                    <tbody>
                      %s
                    </tbody>
                  </table>
                  <p class="total">Total: %s</p>
                </body>
                </html>
                """.formatted(
                pedido.getDataEmissao().format(DATA_FMT),
                escaparHtml(pedido.getCliente().getNomeOficial()),
                linhasItens,
                MOEDA.format(pedido.getValorTotal())
        );
    }

private byte[] converterHtmlParaPdf(String html) {
    try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
        PdfRendererBuilder builder = new PdfRendererBuilder();
        builder.useFastMode();
        builder.withHtmlContent(html, null);
        builder.toStream(outputStream);
        builder.run();
        return outputStream.toByteArray();
    } catch (IOException e) {
        throw new IllegalStateException("Erro ao gerar PDF a partir do HTML do orçamento", e);
    }
}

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