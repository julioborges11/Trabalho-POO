package pagamento;

import contrato.PagamentoService;
import modelo.DoacaoMonetaria;

public class PixService implements PagamentoService {

    @Override
    public boolean processarPagamento(DoacaoMonetaria doacao){
        System.out.println("Processando pagamento de " + doacao.valorDoacao() + " R$ via Pix...");
        return true;
    }

}
