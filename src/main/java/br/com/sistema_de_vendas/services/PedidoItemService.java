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
public class PedidoItemService {

        private static final BigDecimal CEM = BigDecimal.valueOf(100);

        private final ProdutoService produtoService;
        private final TabelaPrecoService tabelaPrecoService;
        private final NcmEstadoService ncmEstadoService;

        @Transactional(readOnly = true)
        public PedidoItemModel montarItem(BigDecimal desconto, PedidoItemInputDTO dto, TabelaPrecoModel tabela,
                        String estado, PrazoModel prazo) {
                ProdutoModel produto = produtoService.buscarPorId(dto.idProduto())
                                .orElseThrow(() -> new BusinessException("Produto não encontrado"));

                BigDecimal quantidade = BigDecimal.valueOf(dto.quantidade());
                BigDecimal precoTabela = tabelaPrecoService.buscarItem(tabela, produto).getPreco();

                BigDecimal descontoInformado = desconto != null ? desconto : BigDecimal.ZERO;
                BigDecimal fatorDesconto = descontoInformado.divide(CEM, 4, RoundingMode.HALF_UP);
                BigDecimal precoUnitario = precoTabela
                                .multiply(BigDecimal.ONE.subtract(fatorDesconto))
                                .setScale(2, RoundingMode.HALF_UP);

                BigDecimal descontoPrazo = desconto != null ? desconto : BigDecimal.ZERO;
                BigDecimal descontoPrazoInformado = descontoPrazo.divide(CEM, 4, RoundingMode.HALF_UP);

                precoUnitario = precoUnitario
                                .multiply(BigDecimal.ONE.subtract(descontoPrazoInformado))
                                .setScale(2, RoundingMode.HALF_UP);


                BigDecimal ipiAliquota = produto.getIpi().divide(CEM, 6, RoundingMode.HALF_UP);
                BigDecimal ipiValor = precoUnitario
                                .multiply(ipiAliquota)
                                .multiply(quantidade)
                                .setScale(2, RoundingMode.HALF_UP);

                NcmEstadoModel ncmModeloEstado = ncmEstadoService.buscarAliquota(produto.getNcm(), estado);
                BigDecimal stAliquota = ncmModeloEstado.getAliquota().divide(CEM, 6, RoundingMode.HALF_UP);
                BigDecimal stValor = precoUnitario
                                .multiply(quantidade)
                                .multiply(stAliquota)
                                .setScale(2, RoundingMode.HALF_UP);

                BigDecimal valorTotalSemImpostos = precoUnitario.multiply(quantidade).setScale(2, RoundingMode.HALF_UP);
                BigDecimal valorBruto = valorTotalSemImpostos.add(ipiValor).add(stValor);

                PedidoItemModel item = new PedidoItemModel();

                BigDecimal quantidadeEmbalagem = BigDecimal.valueOf(produto.getQtdPorEmbalagem());
                BigDecimal custoUnitarioCliente = valorBruto
                                .divide(quantidadeEmbalagem, 6, RoundingMode.HALF_UP)
                                .divide(quantidade, 2, RoundingMode.HALF_UP);
                item.setCustoUnitarioCliente(custoUnitarioCliente);
                item.setQuantidade(dto.quantidade());
                item.setProduto(produto);
                item.setProdutoTabelaPreco(tabelaPrecoService.buscarItem(tabela, produto));
                item.setPrecoUnitario(precoUnitario);
                item.setValorTotalSemImpostos(valorTotalSemImpostos);
                item.setValorIpi(ipiValor);
                item.setValorSt(stValor);
                item.setValorBruto(valorBruto);

                return item;
        }
}