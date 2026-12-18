package br.com.sistema_de_vendas.services;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.PedidoItemInputDTO;
import br.com.sistema_de_vendas.models.NcmEstadoModel;
import br.com.sistema_de_vendas.models.PedidoItemModel;
import br.com.sistema_de_vendas.models.PrazoModel;
import br.com.sistema_de_vendas.models.ProdutoModel;
import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
/**
 * Serviço responsável por montar e calcular os itens de um pedido, aplicando
 * validações de entrada, descontos comerciais/financeiros e tributos (IPI e ST).
 */
public class PedidoItemService {

    /** Base percentual usada para converter alíquotas e descontos em fator decimal. */
    private static final BigDecimal CEM = BigDecimal.valueOf(100);

    private final ProdutoService produtoService;
    private final TabelaPrecoService tabelaPrecoService;
    private final NcmEstadoService ncmEstadoService;

    /**
     * Monta um {@link PedidoItemModel} calculado a partir do produto, tabela de preço,
     * descontos (comercial e de prazo) e alíquotas fiscais por UF.
     *
     * @param desconto percentual de desconto comercial (0 a 100); pode ser nulo.
     * @param dto      dados de entrada do item (produto e quantidade).
     * @param tabela   tabela de preço vigente para o pedido.
     * @param estado   UF de destino usada na consulta de ST.
     * @param prazo    condição de prazo com percentual de desconto financeiro; pode ser nulo.
     * @return item de pedido preenchido com valores e impostos calculados.
     */
    @Transactional(readOnly = true)
    public PedidoItemModel montarItem(BigDecimal desconto, PedidoItemInputDTO dto, TabelaPrecoModel tabela,
            String estado, PrazoModel prazo) {
        validarParametros(dto, tabela);

        ProdutoModel produto = produtoService.buscarPorId(dto.idProduto())
                .orElseThrow(() -> new BusinessException("Produto não encontrado"));

        int qtdEmbalagemInt = produto.getQtdPorEmbalagem();
        if (qtdEmbalagemInt <= 0) {
            throw new BusinessException("Quantidade por embalagem inválida para o produto");
        }

        // Consulta o item da tabela uma única vez para reutilizar no preço e no vínculo do pedido.
        var itemTabela = tabelaPrecoService.buscarItem(tabela, produto);
        BigDecimal precoTabela = itemTabela.getPreco();
        BigDecimal quantidade = BigDecimal.valueOf(dto.quantidade());

        // Aplica desconto comercial e desconto do prazo de forma composta (encadeada).
        BigDecimal descontoComercial = normalizarPercentual(desconto);
        BigDecimal descontoPrazo = (prazo != null) ? normalizarPercentual(prazo.getDesconto()) : BigDecimal.ZERO;

        BigDecimal fatorComercial = BigDecimal.ONE.subtract(descontoComercial.divide(CEM, 6, RoundingMode.HALF_UP));
        BigDecimal fatorPrazo = BigDecimal.ONE.subtract(descontoPrazo.divide(CEM, 6, RoundingMode.HALF_UP));

        BigDecimal precoUnitario = precoTabela
                .multiply(fatorComercial)
                .multiply(fatorPrazo)
                .setScale(2, RoundingMode.HALF_UP);

        // Calcula IPI com proteção contra alíquota nula.
        BigDecimal ipiPct = produto.getIpi() != null ? produto.getIpi() : BigDecimal.ZERO;
        BigDecimal ipiAliquota = ipiPct.divide(CEM, 6, RoundingMode.HALF_UP);
        BigDecimal ipiValor = precoUnitario
                .multiply(ipiAliquota)
                .multiply(quantidade)
                .setScale(2, RoundingMode.HALF_UP);

        // Busca alíquota ST por NCM e UF; mantém zero se não houver alíquota cadastrada.
        NcmEstadoModel ncmModeloEstado = ncmEstadoService.buscarAliquota(produto.getNcm(), estado);
        BigDecimal stPct = (ncmModeloEstado != null && ncmModeloEstado.getAliquota() != null)
                ? ncmModeloEstado.getAliquota()
                : BigDecimal.ZERO;
        BigDecimal stAliquota = stPct.divide(CEM, 6, RoundingMode.HALF_UP);
        BigDecimal stValor = precoUnitario
                .multiply(quantidade)
                .multiply(stAliquota)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal valorTotalSemImpostos = precoUnitario.multiply(quantidade).setScale(2, RoundingMode.HALF_UP);
        BigDecimal valorBruto = valorTotalSemImpostos.add(ipiValor).add(stValor);

        // Mantém a divisão por embalagem e quantidade; ajuste se a regra do negócio for por unidade.
        BigDecimal quantidadeEmbalagem = BigDecimal.valueOf(qtdEmbalagemInt);
        BigDecimal custoUnitarioCliente = valorBruto
                .divide(quantidadeEmbalagem, 6, RoundingMode.HALF_UP)
                .divide(quantidade, 2, RoundingMode.HALF_UP);

        PedidoItemModel item = new PedidoItemModel();
        item.setCustoUnitarioCliente(custoUnitarioCliente);
        item.setQuantidade(dto.quantidade());
        item.setProduto(produto);
        item.setProdutoTabelaPreco(itemTabela);
        item.setPrecoUnitario(precoUnitario);
        item.setValorTotalSemImpostos(valorTotalSemImpostos);
        item.setValorIpi(ipiValor);
        item.setValorSt(stValor);
        item.setValorBruto(valorBruto);

        return item;
    }

    /** Valida parâmetros obrigatórios antes de consultar dependências ou calcular valores. */
    private void validarParametros(PedidoItemInputDTO dto, TabelaPrecoModel tabela) {
        if (dto == null || dto.quantidade() <= 0) {
            throw new BusinessException("Quantidade do item deve ser maior que zero");
        }
        if (tabela == null) {
            throw new BusinessException("Tabela de preço é obrigatória");
        }
    }

    /** Garante que percentuais nulos virem zero e rejeita valores fora de 0 a 100. */
    private BigDecimal normalizarPercentual(BigDecimal percentual) {
        if (percentual == null) {
            return BigDecimal.ZERO;
        }
        if (percentual.compareTo(BigDecimal.ZERO) < 0 || percentual.compareTo(CEM) > 0) {
            throw new BusinessException("Percentual fora do intervalo permitido (0 a 100)");
        }
        return percentual;
    }
}