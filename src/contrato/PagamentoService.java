package contrato;

import modelo.DoacaoMonetaria;

public interface PagamentoService {

    public boolean processarPagamento(DoacaoMonetaria doacao);
}
