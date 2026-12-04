package gerenciadores;

import contrato.PagamentoService;
import modelo.DoacaoMonetaria;
import modelo.FormaPagamento;
import pagamento.*;

import java.util.EnumMap;
import java.util.Map;

public class GerenciadorPagamentos {

    private final Map<FormaPagamento, PagamentoService> servicos;

    public GerenciadorPagamentos() {

        servicos = new EnumMap<>(FormaPagamento.class);

        servicos.put(FormaPagamento.PIX, new PixService());

        servicos.put(FormaPagamento.CARTAO_CREDITO, new CartaoCreditoService());

        servicos.put(FormaPagamento.CARTAO_DEBITO, new CartaoDebitoService());

        servicos.put(FormaPagamento.BOLETO, new BoletoService());
    }

    public boolean processarPagamento(DoacaoMonetaria doacao) {

        PagamentoService service =
                servicos.get(doacao.getFormaPagamento());

        if(service == null){
            throw new IllegalArgumentException("Forma de pagamento não suportada!");
        }

        return service.processarPagamento(doacao);
    }

}
