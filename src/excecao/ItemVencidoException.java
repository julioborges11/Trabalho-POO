package excecao;

import java.time.LocalDate;

public class ItemVencidoException extends PlataformaDoacaoException{
    private final String item;
    private final LocalDate validade;

    public ItemVencidoException(String item, LocalDate validade){
        super("Item '" + item + "' com validade vencida em " + validade);
        this.item = item;
        this.validade = validade;
    }

    public String getItem() { return item; }

    public LocalDate getValidade() { return validade; }
}
