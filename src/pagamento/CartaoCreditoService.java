package pagamento;

import contrato.PagamentoService;
import modelo.DoacaoMonetaria;

public class CartaoCreditoService implements PagamentoService {

    @Override
    public boolean processarPagamento(DoacaoMonetaria docao){
        System.out.println("Processando pagamento de " + docao.valorDoacao() + " R$ via cartão de crédito...");
        return true;
    }

}
