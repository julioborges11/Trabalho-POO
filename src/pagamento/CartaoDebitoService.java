package pagamento;

import contrato.PagamentoService;
import modelo.DoacaoMonetaria;

public class CartaoDebitoService implements PagamentoService {

    @Override
    public boolean processarPagamento(DoacaoMonetaria doacao){
        System.out.println("Processando pagamento de " + doacao.valorDoacao() + " R$ via cartão de debito...");
        return true;
    }

}
