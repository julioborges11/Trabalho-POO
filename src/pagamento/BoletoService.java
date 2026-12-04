package pagamento;

import contrato.PagamentoService;
import modelo.DoacaoMonetaria;

public class BoletoService implements PagamentoService {

    @Override
    public boolean processarPagamento(DoacaoMonetaria doacao){
        System.out.println("Processando pagamento de " + doacao.valorDoacao() + " via boleto...");
        return true;
    }


}
