package modelo;

import java.util.ArrayList;
import java.util.List;

public class DoacaoItem<T extends ItemDoacao> extends Doacao {

    private final T item;

    public DoacaoItem(String id, Doador doador, Campanha campanha, T item){
        super(id, doador, campanha);
        this.item = item;
    }

    public T getItem() {
        return item;
    }

    @Override
    public String getDetalhesDoacao(){
        return String.format("Doação de %s", item.gerarResumo());
    }

    @Override
    public TipoDoacao getTipo(){
        return TipoDoacao.ITEM;
    }

}
